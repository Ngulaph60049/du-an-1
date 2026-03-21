package util;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 * Lớp tiện ích chuyển ResultSet -> Bean, đã sửa lỗi mapping CamelCase
 */
public class XQuery_Hoang {

    public static <B> B getSingleBean(Class<B> beanClass, String sql, Object... values) {
        List<B> list = XQuery_Hoang.getBeanList(beanClass, sql, values);
        if (!list.isEmpty()) {
            return list.get(0);
        }
        return null;
    }

    public static <B> List<B> getBeanList(Class<B> beanClass, String sql, Object... values) {
        List<B> list = new ArrayList<>();
        ResultSet rs = null;
        try {
            rs = XJdbc.executeQuery(sql, values);
            while (rs.next()) {
                list.add(XQuery_Hoang.readBean(rs, beanClass));
            }
        } catch (Exception ex) {
            // In ra thông báo lỗi chi tiết để dễ debug hơn
            System.err.println("XQuery Error during bean mapping: " + ex.getMessage()); 
            throw new RuntimeException(ex);
        } finally {
            if (rs != null) {
                try {
                    Statement stmt = rs.getStatement();
                    rs.close();
                    if (stmt != null) stmt.close();
                } catch (SQLException e) {
                    // ignore
                }
            }
        }
        return list;
    }

    private static <B> B readBean(ResultSet resultSet, Class<B> beanClass) throws Exception {
        B bean = beanClass.getDeclaredConstructor().newInstance();
        Method[] methods = beanClass.getDeclaredMethods();
        ResultSetMetaData meta = resultSet.getMetaData();

        for (Method method : methods) {
            String name = method.getName();
            // Chỉ xử lý các Setter có một tham số
            if (!name.startsWith("set") || method.getParameterCount() != 1) continue;

            String tempColName = name.substring(3); // setMaSanPhamChiTiet -> MaSanPhamChiTiet
            
            // ⭐ SỬA LỖI QUAN TRỌNG: Chuyển MaSanPhamChiTiet -> maSanPhamChiTiet (Lower Camel Case)
            // Việc này đảm bảo logic camelToSnake bên dưới hoạt động chính xác
            String colName;
            if (tempColName.length() > 0) {
                 colName = Character.toLowerCase(tempColName.charAt(0)) + tempColName.substring(1);
            } else {
                continue; // Tên Setter không có nội dung sau "set"
            }

            String foundCol = findColumnLabel(meta, colName);
            if (foundCol == null) {
                // không tìm cột tương ứng, bỏ qua setter
                continue;
            }

            try {
                Object value = resultSet.getObject(foundCol);

                // --- [Giữ nguyên logic chuyển đổi kiểu dữ liệu] ---
                
                // Convert BigDecimal -> numeric primitives
                if (value instanceof BigDecimal) {
                    Class<?> paramType = method.getParameterTypes()[0];
                    BigDecimal bd = (BigDecimal) value;
                    if (paramType == Double.class || paramType == double.class) {
                        value = bd.doubleValue();
                    } else if (paramType == Float.class || paramType == float.class) {
                        value = bd.floatValue();
                    } else if (paramType == Integer.class || paramType == int.class) {
                        value = bd.intValue();
                    } else if (paramType == Long.class || paramType == long.class) {
                        value = bd.longValue();
                    }
                }

                // Convert java.sql.Date -> java.time.LocalDate or java.sql.Date/java.util.Date
                if (value instanceof java.sql.Date) {
                    Class<?> paramType = method.getParameterTypes()[0];
                    if (paramType == java.time.LocalDate.class) {
                        value = ((java.sql.Date) value).toLocalDate();
                    } else if (paramType == java.sql.Date.class) {
                        // keep
                    } else if (paramType == java.util.Date.class) {
                        value = new java.util.Date(((java.sql.Date) value).getTime());
                    }
                }

                // Convert java.sql.Timestamp -> LocalDateTime
                if (value instanceof java.sql.Timestamp) {
                    Class<?> paramType = method.getParameterTypes()[0];
                    if (paramType == java.time.LocalDateTime.class) {
                        value = ((java.sql.Timestamp) value).toLocalDateTime();
                    }
                }

                // Convert numeric/bit -> Boolean if setter expects Boolean
                if (value != null) {
                    Class<?> paramType = method.getParameterTypes()[0];
                    if ((value instanceof Integer || value instanceof Short || value instanceof Byte)
                             && (paramType == Boolean.class || paramType == boolean.class)) {
                        int intVal = ((Number) value).intValue();
                        value = intVal != 0;
                    } else if (value instanceof Boolean && (paramType == Integer.class || paramType == int.class)) {
                         value = ((Boolean) value) ? 1 : 0;
                    }
                }

                // Nếu value là null và setter nhận primitive -> bỏ qua
                Class<?> paramType = method.getParameterTypes()[0];
                if (value == null && paramType.isPrimitive()) {
                    continue;
                }

                // Nếu kiểu không tương thích nhưng setter nhận String -> toString()
                if (value != null && !paramType.isInstance(value)) {
                    if (paramType == String.class) {
                        value = value.toString();
                    }
                }
                
                // --- [Kết thúc logic chuyển đổi kiểu dữ liệu] ---

                method.invoke(bean, value);
            } catch (IllegalArgumentException e) {
                Object dbVal = null;
                try { dbVal = resultSet.getObject(foundCol); } catch (Exception ex) { /* ignore */ }
                System.out.printf("'%s': illegal argument! expected %s but got %s%n",
                         name.substring(3),
                         method.getParameterTypes()[0].getName(),
                         (dbVal != null ? dbVal.getClass().getName() : "null"));
            } catch (InvocationTargetException e) {
                System.out.printf("'%s': exception thrown by invoked method: %s%n", name.substring(3), e.getTargetException());
            } catch (IllegalAccessException e) {
                System.out.printf("'%s': method does not have access!%n", name.substring(3));
            }
        }
        return bean;
    }

    /**
     * Tìm label cột tương ứng (case-insensitive). Thử: exact, lower, upper, camel->snake.
     */
    private static String findColumnLabel(ResultSetMetaData meta, String colName) throws SQLException {
        int cols = meta.getColumnCount();
        
        // 1. Thử exact, case-insensitive (ví dụ: tìm maSanPhamChiTiet hoặc ma_san_pham_chi_tiet)
        for (int i = 1; i <= cols; i++) {
            String label = meta.getColumnLabel(i);
            if (label.equalsIgnoreCase(colName)) return label;
        }
        
        // 2. Thử camelCase -> snake_case (ví dụ: maSanPhamChiTiet -> ma_san_pham_chi_tiet)
        String snake = camelToSnake(colName);
        if (!snake.equals(colName)) { // Tránh lặp lại nếu colName đã là snake_case
             for (int i = 1; i <= cols; i++) {
                String label = meta.getColumnLabel(i);
                if (label.equalsIgnoreCase(snake)) return label;
            }
        }
        
        // Các bước tìm kiếm 'lower' và 'upper' ban đầu thường ít hiệu quả hơn
        // vì chúng không tính đến dấu gạch dưới, nhưng tôi giữ lại logic chính:
        
        // 3. Thử lower (thường không cần thiết nếu đã có bước 1)
        String lower = colName.toLowerCase();
        for (int i = 1; i <= cols; i++) {
            String label = meta.getColumnLabel(i);
            if (label.equalsIgnoreCase(lower)) return label;
        }
        
        // 4. Thử upper (thường không cần thiết nếu đã có bước 1)
        String upper = colName.toUpperCase();
        for (int i = 1; i <= cols; i++) {
            String label = meta.getColumnLabel(i);
            if (label.equalsIgnoreCase(upper)) return label;
        }

        return null;
    }

    /**
     * Chuyển đổi từ camelCase (ví dụ: maSanPhamChiTiet) sang snake_case (ma_san_pham_chi_tiet).
     */
    private static String camelToSnake(String s) {
        if (s == null || s.isEmpty()) return s;
        StringBuilder sb = new StringBuilder();
        char[] chars = s.toCharArray();
        for (int i = 0; i < chars.length; i++) {
            char c = chars[i];
            // Nếu là chữ hoa và không phải ký tự đầu tiên
            if (Character.isUpperCase(c)) {
                if (i > 0) sb.append('_');
                sb.append(Character.toLowerCase(c));
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }

    /**
     * Truy vấn lấy về một giá trị duy nhất (ví dụ COUNT, SUM, MAX...)
     */
    public static Object getSingleValue(String sql, Object... values) {
        ResultSet rs = null;
        try {
            rs = XJdbc.executeQuery(sql, values);
            if (rs.next()) {
                return rs.getObject(1);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        } finally {
            if (rs != null) {
                try {
                    Statement stmt = rs.getStatement();
                    rs.close();
                    if (stmt != null) stmt.close();
                } catch (SQLException ex) { /* ignore */ }
            }
        }
        return null;
    }

    public static void main(String[] args) {
        // test nhanh nếu cần
    }
}