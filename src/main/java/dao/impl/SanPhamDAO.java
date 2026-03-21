package dao.impl;


import entity.SanPham;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;



public class SanPhamDAO {

    private Connection getConnection() throws SQLException {
        // ... (Thiết lập kết nối CSDL)
        throw new UnsupportedOperationException("Chưa thiết lập kết nối CSDL thực tế.");
    }

    public List<SanPham> findAll() {
        List<SanPham> list = new ArrayList<>();
        // Tên cột SQL: ma_san_pham, ten_san_pham, gia_ban_le, hinh_anh
        String sql = "SELECT ma_san_pham, ma_thuong_hieu, ma_don_vi_tinh, ten_san_pham, gia_ban_le, hinh_anh FROM san_pham";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                SanPham sp = new SanPham();
                
                sp.setMaSanPham(rs.getString("ma_san_pham"));
                sp.setMaThuongHieu(rs.getString("ma_thuong_hieu"));
                sp.setMaDonViTinh(rs.getString("ma_don_vi_tinh"));
                sp.setTenSanPham(rs.getString("ten_san_pham"));
                sp.setGiaBanLe(rs.getBigDecimal("gia_ban_le"));
                sp.setHinhAnh(rs.getString("hinh_anh")); // <<-- Đảm bảo khớp
                list.add(sp);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}