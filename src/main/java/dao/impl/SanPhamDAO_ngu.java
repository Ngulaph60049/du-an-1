/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao.impl;

import entity.SanPhamViewModel_ngu;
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
public class SanPhamDAO_ngu {
    public List<SanPhamViewModel_ngu> getAllSanPham() {
        List<SanPhamViewModel_ngu> list = new ArrayList<>();
        String sql = "SELECT spct.ma_san_pham_chi_tiet, sp.ten_san_pham, "
                   + "ms.ten_mau, kc.ten_kich_co, sp.gia_ban_le, spct.so_luong_ton "
                   + "FROM san_pham_chi_tiet spct "
                   + "JOIN san_pham sp ON spct.ma_san_pham = sp.ma_san_pham "
                   + "JOIN mau_sac ms ON spct.ma_mau = ms.ma_mau "
                   + "JOIN kich_co kc ON spct.ma_kich_co = kc.ma_kich_co "
                   + "WHERE sp.trang_thai = 1"; // Chỉ lấy sp đang bán (tùy chọn)

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                SanPhamViewModel_ngu sp = new SanPhamViewModel_ngu(
                    rs.getString("ma_san_pham_chi_tiet"),
                    rs.getString("ten_san_pham"),
                    rs.getString("ten_mau"),
                    rs.getString("ten_kich_co"),
                    rs.getDouble("gia_ban_le"),
                    rs.getInt("so_luong_ton")
                );
                list.add(sp);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}
