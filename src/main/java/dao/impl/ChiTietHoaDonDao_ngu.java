/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao.impl;

/**
 *
 * @author LE ANH NGU
 */
import entity.ChiTietHoaDon_ngu;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import util.XJdbc;
public class ChiTietHoaDonDao_ngu {
    // Câu lệnh SQL của bạn, được sử dụng để JOIN dữ liệu từ nhiều bảng
    private static final String SELECT_DETAILS_SQL = 
        "SELECT " +
            "CT.ma_san_pham_chi_tiet AS MaSPCT, " + 
            "SP.ten_san_pham AS TenSP, " + 
            "CT.so_luong AS SoLuong, " +
            "CT.don_gia_ban AS DonGia, " +
            "CT.tien_giam_gia_san_pham AS GiamGia, " +
            "CT.don_gia_sau_giam_san_pham * CT.so_luong AS ThanhTien, " +
            "HD.trang_thai_thanh_toan AS TrangThai " + 
        "FROM " +
            "chi_tiet_hoa_don CT " + 
        "JOIN " +
            "san_pham_chi_tiet SPCT ON CT.ma_san_pham_chi_tiet = SPCT.ma_san_pham_chi_tiet " + 
        "JOIN " +
            "san_pham SP ON SPCT.ma_san_pham = SP.ma_san_pham " + 
        "JOIN " +
            "hoa_don HD ON CT.ma_hoa_don = HD.ma_hoa_don " + 
        "WHERE " +
            "CT.ma_hoa_don = ?";
    

public List<ChiTietHoaDon_ngu> findDetailsByInvoiceId(String maHoaDon) {
    List<ChiTietHoaDon_ngu> listChiTiet = new ArrayList<>();
    
    // Sử dụng Try-with-resources để tự động đóng Connection, PreparedStatement, và ResultSet
    try (Connection con = XJdbc.openConnection(); // Lấy kết nối
         PreparedStatement pstmt = con.prepareStatement(SELECT_DETAILS_SQL)) { // Chuẩn bị lệnh SQL
        
        // 1. Gán tham số cho dấu '?' (maHoaDon)
        pstmt.setString(1, maHoaDon);
        
        // 2. Thực thi truy vấn và nhận ResultSet
        try (ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                // 3. Đổ dữ liệu từ ResultSet vào đối tượng ChiTietHoaDon
                // Tên cột phải khớp với AS (Alias) trong câu lệnh SELECT (MaSPCT, TenSP,...)
                ChiTietHoaDon_ngu ct = new ChiTietHoaDon_ngu(
                    rs.getString("MaSPCT"),
                    rs.getString("TenSP"),
                    rs.getInt("SoLuong"),
                    rs.getBigDecimal("DonGia"),
                    rs.getBigDecimal("GiamGia"),
                    rs.getBigDecimal("ThanhTien"),
                    rs.getString("TrangThai")
                );
                listChiTiet.add(ct);
            }
        } 
    } catch (SQLException e) {
        // Xử lý lỗi kết nối hoặc truy vấn
        System.err.println("Lỗi khi tải chi tiết hóa đơn: " + e.getMessage());
        e.printStackTrace();
        // Bạn nên ném (throw) một ngoại lệ RuntimeException hoặc tùy chỉnh 
        // để lớp giao diện (UI) có thể xử lý lỗi một cách rõ ràng hơn,
        // thay vì chỉ in ra console.
        throw new RuntimeException("Không thể tải chi tiết hóa đơn từ CSDL.", e);
    }
    return listChiTiet;
}
}
