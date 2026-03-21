package dao.impl;

import entity.HoaDon;
import util.XJdbc;
import java.util.List;
import java.math.BigDecimal;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.sql.SQLException;
import java.util.Random;

public class HoaDonDAO {
    
    // Khai báo các câu lệnh SQL
    private final String INSERT = 
        "INSERT INTO hoa_don (ma_hoa_don, ma_khach_hang, ma_nhan_vien, tong_thanh_toan, giam_gia_hoa_don, tien_khach_tra, hinh_thuc_thanh_toan, trang_thai_thanh_toan) " +
        "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        
    private final String SELECT_BY_MAHD = "SELECT * FROM hoa_don WHERE ma_hoa_don = ?";
    private final String UPDATE_KHACHHANG = "UPDATE hoa_don SET ma_khach_hang = ? WHERE ma_hoa_don = ?";
    private final String UPDATE_TONGTHANHTOAN = "UPDATE hoa_don SET tong_thanh_toan = ? WHERE ma_hoa_don = ?";
    private final String UPDATE_TRANGTHAI = "UPDATE hoa_don SET trang_thai_thanh_toan = ? WHERE ma_hoa_don = ?";
    
    // Câu lệnh SQL để hoàn tất thanh toán (Bao gồm FIX thiếu giam_gia_hoa_don)
    private final String UPDATE_PAYMENT_SQL = 
        "UPDATE hoa_don SET " +
        "trang_thai_thanh_toan = ?, " +
        "tong_thanh_toan = ?, " +
        "giam_gia_hoa_don = ?, " + // 🔥 ĐÃ THÊM GIÁ TRỊ GIẢM GIÁ
        "tien_khach_tra = ?, " + 
        "tien_thua = ?, " +
        "hinh_thuc_thanh_toan = ?, " +
        "ngay_lap = GETDATE() " + // Cập nhật ngày thanh toán
        "WHERE ma_hoa_don = ?";

    private final String DELETE = "DELETE FROM hoa_don WHERE ma_hoa_don = ?";
    private final String GET_TONG_THANH_TOAN_BY_MAHD = "SELECT tong_thanh_toan FROM hoa_don WHERE ma_hoa_don = ?";
    private final String SELECT_ALL = "SELECT * FROM hoa_don";
    private final String SELECT_BY_STATUS = "SELECT * FROM hoa_don WHERE trang_thai_thanh_toan = ?";
    private final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM hoa_don WHERE trang_thai_thanh_toan = ?";
    
    // Phương thức ánh xạ từ ResultSet sang HoaDon object
    private HoaDon mapResultSetToHoaDon(ResultSet rs) throws SQLException {
        HoaDon hd = new HoaDon();
        hd.setMaHoaDon(rs.getString("ma_hoa_don"));
        hd.setMaKhachHang(rs.getString("ma_khach_hang"));
        hd.setMaNhanVien(rs.getString("ma_nhan_vien"));
        hd.setNgayLap(rs.getDate("ngay_lap")); 
        hd.setTongThanhToan(rs.getBigDecimal("tong_thanh_toan"));
        hd.setGiamGiaHoaDon(rs.getBigDecimal("giam_gia_hoa_don"));
        hd.setTienKhachTra(rs.getBigDecimal("tien_khach_tra")); 
        hd.setHinhThucThanhToan(rs.getString("hinh_thuc_thanh_toan"));
        hd.setTrangThaiThanhToan(rs.getString("trang_thai_thanh_toan"));
        return hd;
    }
    
    // Phương thức helper thực thi truy vấn và ánh xạ
    private List<HoaDon> executeQuery(String sql, Object... args) {
        List<HoaDon> list = new ArrayList<>();
        try (ResultSet rs = XJdbc.executeQuery(sql, args)) {
            while (rs.next()) {
                list.add(mapResultSetToHoaDon(rs));
            }
            return list;
        } catch (SQLException ex) {
            throw new RuntimeException("Lỗi khi truy vấn danh sách hóa đơn.", ex);
        }
    }
    
    // Phương thức insert
    public int insert(HoaDon hd) {
        // Giả định "KL000" là mã Khách lẻ mặc định
        return XJdbc.executeUpdate(INSERT,
             hd.getMaHoaDon(),
             hd.getMaKhachHang() == null ? "KL000" : hd.getMaKhachHang(),
             hd.getMaNhanVien(),
             hd.getTongThanhToan() == null ? BigDecimal.ZERO : hd.getTongThanhToan(),
             hd.getGiamGiaHoaDon() == null ? BigDecimal.ZERO : hd.getGiamGiaHoaDon(),
             hd.getTienKhachTra() == null ? BigDecimal.ZERO : hd.getTienKhachTra(),
             hd.getHinhThucThanhToan() == null ? "Tiền mặt" : hd.getHinhThucThanhToan(),
             hd.getTrangThaiThanhToan() == null ? "Hóa đơn chờ" : hd.getTrangThaiThanhToan()
        );
    }
    
    // Phương thức delete
    public int delete(String maHD) {
        return XJdbc.executeUpdate(DELETE, maHD);
    }
    
    // Phương thức tìm kiếm theo Mã Hóa đơn
    public HoaDon findByMaHD(String maHD) {
        List<HoaDon> list = executeQuery(SELECT_BY_MAHD, maHD);
        return list.isEmpty() ? null : list.get(0);
    }

    // Phương thức tìm kiếm tất cả
    public List<HoaDon> findAll() {
        return executeQuery(SELECT_ALL);
    }

    // Phương thức tìm kiếm theo Trạng thái
    public List<HoaDon> findByTrangThai(String status) {
        return executeQuery(SELECT_BY_STATUS, status);
    }

    // Phương thức cập nhật Mã Khách hàng
    public int updateMaKhachHang(String maKH, String maHD) {
        return XJdbc.executeUpdate(UPDATE_KHACHHANG, maKH, maHD);
    }
    
    // Phương thức cập nhật Tổng thanh toán
    public int updateTongThanhToan(String maHD, BigDecimal tongThanhToan) {
        return XJdbc.executeUpdate(UPDATE_TONGTHANHTOAN, tongThanhToan, maHD);
    }
    
    // Phương thức cập nhật Trạng thái (để hủy HĐ hoặc cập nhật trạng thái khác)
    public int updateTrangThai(String maHD, String trangThai) {
        return XJdbc.executeUpdate(UPDATE_TRANGTHAI, trangThai, maHD);
    }
    
    // 🔥 PHƯƠNG THỨC QUAN TRỌNG ĐÃ ĐƯỢC FIX LỖI GIẢM GIÁ 🔥
    // Cập nhật thông tin thanh toán cuối cùng của Hóa đơn.
    public int updatePaymentInfo(HoaDon hoaDon) {
        try {
            return XJdbc.executeUpdate(
                UPDATE_PAYMENT_SQL, 
                hoaDon.getTrangThaiThanhToan(),
                hoaDon.getTongThanhToan(),
                hoaDon.getGiamGiaHoaDon(), // ✅ THAM SỐ GIẢM GIÁ ĐÃ ĐƯỢC THÊM
                hoaDon.getTienKhachTra(),
                hoaDon.getTienThua(),
                hoaDon.getHinhThucThanhToan(),
                hoaDon.getMaHoaDon()
            );
        } catch (Exception e) {
            throw new RuntimeException("Lỗi khi cập nhật thông tin thanh toán cho HĐ " + hoaDon.getMaHoaDon(), e);
        }
    }

    // Phương thức đếm số lượng hóa đơn theo trạng thái
    public int countByStatus(String status) {
        try {
            Integer count = XJdbc.getValue(COUNT_BY_STATUS, status);
            return (count != null) ? count : 0;
        } catch (Exception ex) {
            System.err.println("Lỗi khi đếm hóa đơn theo trạng thái '" + status + "': " + ex.getMessage());
            ex.printStackTrace();
            return 0;
        }
    }
    
    // Phương thức lấy Tổng tiền thanh toán (Đã cập nhật) từ DB
    public BigDecimal getTongThanhToanByMaHD(String maHD) {
        try {
            BigDecimal total = XJdbc.getValue(GET_TONG_THANH_TOAN_BY_MAHD, maHD);
            return (total != null) ? total : BigDecimal.ZERO;
        } catch (Exception ex) {
            System.err.println("Lỗi khi lấy Tổng tiền thanh toán cho HĐ: " + maHD);
            ex.printStackTrace();
            return BigDecimal.ZERO; 
        }
    }

    // --- Logic Tự động tạo mã (Giữ nguyên) ---
    
    public String generateNewMaHD() {
        String newMaHD;
        do {
            newMaHD = generateRandomCode(6);
        } while (findByMaHD(newMaHD) != null);
        return newMaHD;
    }

    private String generateRandomCode(int length) {
        String CHARACTERS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        Random random = new Random();
        StringBuilder sb = new StringBuilder(length);
        
        for (int i = 0; i < length; i++) {
            int index = random.nextInt(CHARACTERS.length());
            sb.append(CHARACTERS.charAt(index));
        }
        // Giả định định dạng: "HD" + 4 ký tự ngẫu nhiên (hoặc tùy thuộc vào logic tạo mã của bạn)
        if (length > 2) {
             return "HD" + sb.toString().substring(0, length - 2); 
        } else {
             return "HD" + sb.toString();
        }
    }
}