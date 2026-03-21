package dao.impl;

import entity.KhuyenMaiDisplay;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import util.XJdbc; // Giả định lớp tiện ích kết nối database

/**
 * DAO phục vụ riêng cho Panel NhapMaGiamGia để hiển thị dữ liệu JOIN.
 */
public class NhapMaGiamGiaDao {
    
    // Truy vấn JOIN để lấy tất cả các cột cần thiết, bao gồm Tên sản phẩm, Mức giảm giá, và Trạng thái tính toán.
    private static final String SELECT_ALL_FOR_DISPLAY = 
        "SELECT " +
        "    KM.ma_khuyen_mai, " +
        "    KM.ten_khuyen_mai, " +
        "    KM.ngay_bat_dau, " +
        "    KM.ngay_ket_thuc, " +
        "    SP.ten_san_pham, " + 
        "    KMCT.gia_tri_giam, " + 
        "    CASE " +
        "        WHEN KM.ngay_ket_thuc >= GETDATE() THEN N'Còn hạn' " +
        "        ELSE N'Hết hạn' " +
        "    END AS TrangThaiHienThi " +
        "FROM khuyen_mai KM " +
        "LEFT JOIN khuyen_mai_san_pham_chi_tiet KMCT ON KM.ma_khuyen_mai = KMCT.ma_khuyen_mai " +
        "LEFT JOIN san_pham_chi_tiet SPCT ON KMCT.ma_san_pham_chi_tiet = SPCT.ma_san_pham_chi_tiet " +
        "LEFT JOIN san_pham SP ON SPCT.ma_san_pham = SP.ma_san_pham " +
        "ORDER BY KM.ngay_ket_thuc DESC";

    /**
     * Lấy dữ liệu Khuyến Mãi đã JOIN và tính toán để hiển thị trên bảng.
     * @return List<KhuyenMaiDisplay>
     */
    public List<KhuyenMaiDisplay> getAllForDisplay() {
        List<KhuyenMaiDisplay> list = new ArrayList<>();
        
        try (Connection con = XJdbc.openConnection();
             PreparedStatement ps = con.prepareStatement(SELECT_ALL_FOR_DISPLAY);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                KhuyenMaiDisplay item = new KhuyenMaiDisplay(
                    rs.getString("ma_khuyen_mai"),
                    rs.getString("ten_khuyen_mai"),
                    rs.getDate("ngay_bat_dau"),
                    rs.getDate("ngay_ket_thuc"),
                    rs.getString("ten_san_pham"),
                    rs.getDouble("gia_tri_giam"),
                    rs.getString("TrangThaiHienThi")
                );
                list.add(item);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            System.err.println("Lỗi truy vấn dữ liệu hiển thị Khuyến Mãi.");
        }
        return list;
    }
}