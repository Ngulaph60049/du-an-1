/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao.impl;

import entity.HoaDonChiTietViewModel_ngu;
import entity.HoaDonViewModel_ngu;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import util.DBConnection;




/**
 *
 * @author LE ANH NGU
 */
public class HoaDonDao_ngu {
    public List<HoaDonViewModel_ngu> getAllHoaDon() {
        List<HoaDonViewModel_ngu> list = new ArrayList<>();
        String sql = """
                     SELECT hd.ma_hoa_don, nv.ten_nhan_vien, kh.ten_khach_hang, 
                            hd.trang_thai_thanh_toan, hd.ngay_lap
                     FROM hoa_don hd
                     JOIN nhan_vien nv ON hd.ma_nhan_vien = nv.ma_nhan_vien
                     LEFT JOIN khach_hang kh ON hd.ma_khach_hang = kh.ma_khach_hang
                     ORDER BY hd.ngay_lap DESC
                     """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                HoaDonViewModel_ngu hd = new HoaDonViewModel_ngu(
                    rs.getString("ma_hoa_don"),
                    rs.getString("ten_nhan_vien"),
                    rs.getString("ten_khach_hang"),
                    rs.getString("trang_thai_thanh_toan"),
                    rs.getDate("ngay_lap")
                );
                list.add(hd);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
    
    public List<HoaDonChiTietViewModel_ngu> getChiTietByMaHD(String maHD) {
    List<HoaDonChiTietViewModel_ngu> list = new ArrayList<>();
    
    // Query lấy thông tin sản phẩm, số lượng, giá và tính thành tiền
    String sql = """
                 SELECT 
                    sp.ma_san_pham,
                    sp.ten_san_pham,
                    ct.so_luong,
                    ct.don_gia_ban,
                    ct.tien_giam_gia_san_pham,
                    (ct.so_luong * ct.don_gia_ban - ct.tien_giam_gia_san_pham) AS thanh_tien,
                    hd.trang_thai_thanh_toan
                 FROM chi_tiet_hoa_don ct
                 JOIN san_pham_chi_tiet spct ON ct.ma_san_pham_chi_tiet = spct.ma_san_pham_chi_tiet
                 JOIN san_pham sp ON spct.ma_san_pham = sp.ma_san_pham
                 JOIN hoa_don hd ON ct.ma_hoa_don = hd.ma_hoa_don
                 WHERE ct.ma_hoa_don = ?
                 """;

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {
        
        ps.setString(1, maHD); // Truyền mã hóa đơn vào câu lệnh
        
        try (ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                HoaDonChiTietViewModel_ngu model = new HoaDonChiTietViewModel_ngu(
                    rs.getString("ma_san_pham"),
                    rs.getString("ten_san_pham"),
                    rs.getInt("so_luong"),
                    rs.getBigDecimal("don_gia_ban"),
                    rs.getBigDecimal("tien_giam_gia_san_pham"),
                    rs.getBigDecimal("thanh_tien"),
                    rs.getString("trang_thai_thanh_toan")
                );
                list.add(model);
            }
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
    return list;
}
  public HoaDonViewModel_ngu getHDBangMa(String maHD) {
    String sql = """
                 SELECT 
                    hd.ma_hoa_don, hd.ngay_lap, hd.trang_thai_thanh_toan,
                    hd.tong_thanh_toan, hd.giam_gia_hoa_don, hd.tien_khach_tra, hd.tien_thua,
                    nv.ma_nhan_vien, nv.ten_nhan_vien,
                    kh.ten_khach_hang, kh.so_dien_thoai, kh.dia_chi
                 FROM hoa_don hd
                 JOIN nhan_vien nv ON hd.ma_nhan_vien = nv.ma_nhan_vien
                 LEFT JOIN khach_hang kh ON hd.ma_khach_hang = kh.ma_khach_hang
                 WHERE hd.ma_hoa_don = ?
                 """;
                 
    try (Connection conn = DBConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {
         
        ps.setString(1, maHD);
        ResultSet rs = ps.executeQuery();
        
        if (rs.next()) {
            return new HoaDonViewModel_ngu(
                rs.getString("ma_hoa_don"),             // 1. maHD
    rs.getString("ten_nhan_vien"),          // 2. tenNhanVien (String)
    rs.getString("ten_khach_hang"),         // 3. tenKhachHang (String)
    rs.getString("trang_thai_thanh_toan"),  // 4. trangThai (String)
    rs.getDate("ngay_lap"),                 // 5. ngayTao (Date) - Sửa tên cột thành 'ngay_lap'
    rs.getString("ma_nhan_vien"),           // 6. maNV
    rs.getString("so_dien_thoai"),          // 7. sdt
    rs.getString("dia_chi"),                // 8. diaChi
    rs.getBigDecimal("tong_thanh_toan"),    // 9. tongTien
    rs.getBigDecimal("giam_gia_hoa_don"),   // 10. giamGia
    rs.getBigDecimal("tien_khach_tra"),     // 11. tienKhachDua
    rs.getBigDecimal("tien_thua")
            );
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
    return null; // Không tìm thấy
}
  
  public List<HoaDonViewModel_ngu> search(String keyword, String thoiGian, String trangThai, String pttt) {
    List<HoaDonViewModel_ngu> list = new ArrayList<>();
    
    // 1. Khởi tạo câu lệnh SQL cơ bản
    StringBuilder sql = new StringBuilder("""
         SELECT hd.ma_hoa_don, nv.ten_nhan_vien, kh.ten_khach_hang, 
                hd.trang_thai_thanh_toan, hd.ngay_lap
         FROM hoa_don hd
         JOIN nhan_vien nv ON hd.ma_nhan_vien = nv.ma_nhan_vien
         LEFT JOIN khach_hang kh ON hd.ma_khach_hang = kh.ma_khach_hang
         WHERE 1=1 
         """); // 1=1 để dễ nối chuỗi AND phía sau

    List<Object> params = new ArrayList<>(); // List chứa tham số cho dấu ?

    // 2. Xử lý Tìm kiếm từ khóa (Mã HD, Tên KH, Tên NV)
    if (keyword != null && !keyword.trim().isEmpty()) {
        sql.append("AND (hd.ma_hoa_don LIKE ? OR nv.ten_nhan_vien LIKE ? OR kh.ten_khach_hang LIKE ?) ");
        String key = "%" + keyword + "%";
        params.add(key);
        params.add(key);
        params.add(key);
    }

    // 3. Xử lý Lọc Trạng Thái
    if (trangThai != null && !trangThai.equals("Tất cả")) {
        sql.append("AND hd.trang_thai_thanh_toan = ? ");
        params.add(trangThai);
    }

    // 4. Xử lý Lọc Phương thức thanh toán
    if (pttt != null && !pttt.equals("Tất cả")) {
        sql.append("AND hd.hinh_thuc_thanh_toan = ? ");
        params.add(pttt);
    }

    // 5. Xử lý Lọc Thời gian (SQL Server)
    if (thoiGian != null) {
        switch (thoiGian) {
            case "Hôm nay" -> sql.append("AND CAST(hd.ngay_lap AS DATE) = CAST(GETDATE() AS DATE) ");
            case "Hôm qua" -> sql.append("AND CAST(hd.ngay_lap AS DATE) = CAST(GETDATE()-1 AS DATE) ");
            case "Tháng này" -> sql.append("AND MONTH(hd.ngay_lap) = MONTH(GETDATE()) AND YEAR(hd.ngay_lap) = YEAR(GETDATE()) ");
            case "Năm nay" -> sql.append("AND YEAR(hd.ngay_lap) = YEAR(GETDATE()) ");
        }
    }
    
    // Sắp xếp giảm dần theo ngày
    sql.append("ORDER BY hd.ngay_lap DESC");

    // 6. Thực thi truy vấn
    try (Connection conn = DBConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql.toString())) {
        
        // Gán các tham số vào dấu ?
        for (int i = 0; i < params.size(); i++) {
            ps.setObject(i + 1, params.get(i));
        }

        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
             // ... (Copy đoạn code new HoaDonViewModel_ngu ở hàm getAllHoaDon cũ vào đây) ...
             // Vì đoạn này giống hệt hàm cũ, tôi viết vắn tắt:
             list.add(new HoaDonViewModel_ngu(
                rs.getString("ma_hoa_don"),
                rs.getString("ten_nhan_vien"),
                rs.getString("ten_khach_hang"),
                rs.getString("trang_thai_thanh_toan"),
                rs.getDate("ngay_lap")
             ));
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
    return list;
}
  
  public boolean xoaHoaDon(String maHD) {
    String sqlChiTiet = "DELETE FROM chi_tiet_hoa_don WHERE ma_hoa_don = ?";
    String sqlHoaDon = "DELETE FROM hoa_don WHERE ma_hoa_don = ?";
    
    Connection conn = null;
    PreparedStatement ps1 = null;
    PreparedStatement ps2 = null;
    
    try {
        conn = DBConnection.getConnection();
        // Tắt chế độ tự động lưu để dùng Transaction (xóa cả 2 hoặc không xóa gì cả)
        conn.setAutoCommit(false); 
        
        // 1. Xóa chi tiết hóa đơn trước
        ps1 = conn.prepareStatement(sqlChiTiet);
        ps1.setString(1, maHD);
        ps1.executeUpdate();
        
        // 2. Xóa hóa đơn sau
        ps2 = conn.prepareStatement(sqlHoaDon);
        ps2.setString(1, maHD);
        int result = ps2.executeUpdate();
        
        // Ghi lại thay đổi
        conn.commit();
        return result > 0;
        
    } catch (Exception e) {
        e.printStackTrace();
        try {
            if (conn != null) conn.rollback(); // Nếu lỗi thì hoàn tác
        } catch (Exception ex) {}
        return false;
    } finally {
        // Đóng kết nối
        try {
            if (ps1 != null) ps1.close();
            if (ps2 != null) ps2.close();
            if (conn != null) conn.close();
        } catch (Exception e) {}
    }
}
}
