package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Lớp tiện ích hỗ trợ làm việc với CSDL quan hệ
 */
public class XJdbc_Hoang {

    private static Connection connection;

    public static Connection openConnection() {
        var driver = "com.microsoft.sqlserver.jdbc.SQLServerDriver";
        var dburl = "jdbc:sqlserver://localhost:1433;databaseName=FCap;encrypt=true;trustServerCertificate=true;";
        var username = "sa";
        var password = "123";
        try {
            if (!XJdbc_Hoang.isReady()) {
                Class.forName(driver);
                connection = DriverManager.getConnection(dburl, username, password);
            }
        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException(e);
        }
        return connection;
    }

    public static void closeConnection() {
        try {
            if (XJdbc_Hoang.isReady()) {
                connection.close();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static boolean isReady() {
        try {
            return (connection != null && !connection.isClosed());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Thực thi INSERT/UPDATE/DELETE. Đóng PreparedStatement sau khi thực thi.
     */
    public static int executeUpdate(String sql, Object... values) {
        PreparedStatement stmt = null;
        try {
            stmt = XJdbc_Hoang.getStmt(sql, values);
            return stmt.executeUpdate();
        } catch (SQLException ex) {
            throw new RuntimeException(ex);
        } finally {
            if (stmt != null) {
                try { stmt.close(); } catch (SQLException e) { /* ignore */ }
            }
        }
    }

    /**
     * Truy vấn SELECT. Trả về ResultSet; caller phải đóng ResultSet và Statement (rs.getStatement()).
     */
    public static ResultSet executeQuery(String sql, Object... values) {
        try {
            var stmt = XJdbc_Hoang.getStmt(sql, values);
            return stmt.executeQuery();
        } catch (SQLException ex) {
            throw new RuntimeException(ex);
        }
    }

    /**
     * Lấy một giá trị (cột đầu tiên của bản ghi đầu tiên). Caller không cần đóng ResultSet.
     */
    public static <T> T getValue(String sql, Object... values) {
        ResultSet rs = null;
        try {
            rs = XJdbc_Hoang.executeQuery(sql, values);
            if (rs.next()) {
                return (T) rs.getObject(1);
            }
            return null;
        } catch (SQLException ex) {
            throw new RuntimeException(ex);
        } finally {
            if (rs != null) {
                try {
                    var stmt = rs.getStatement();
                    rs.close();
                    if (stmt != null) stmt.close();
                } catch (SQLException e) { /* ignore */ }
            }
        }
    }

    /**
     * Tạo PreparedStatement từ câu lệnh SQL/PROC
     */
    private static PreparedStatement getStmt(String sql, Object... values) throws SQLException {
        var conn = XJdbc_Hoang.openConnection();
        var stmt = sql.trim().startsWith("{") ? conn.prepareCall(sql) : conn.prepareStatement(sql);
        for (int i = 0; i < values.length; i++) {
            stmt.setObject(i + 1, values[i]);
        }
        return stmt;
    }

    // Demo (không bắt buộc)
    public static void main(String[] args) {
        // test kết nối
        try {
            var conn = XJdbc_Hoang.openConnection();
            System.out.println("Connected: " + (conn != null && !conn.isClosed()));
            XJdbc_Hoang.closeConnection();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
