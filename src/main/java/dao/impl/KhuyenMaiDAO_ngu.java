/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao.impl;

import entity.KhuyenMaiViewModel_ngu;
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
public class KhuyenMaiDAO_ngu {
    public List<KhuyenMaiViewModel_ngu> getAllKhuyenMai() {
        List<KhuyenMaiViewModel_ngu> list = new ArrayList<>();
        String sql = "SELECT \n" +
                     "    km.ma_khuyen_mai,\n" +
                     "    km.ten_khuyen_mai,\n" +
                     "    km.ngay_bat_dau,\n" +
                     "    km.ngay_ket_thuc,\n" +
                     "    ISNULL(sp.ten_san_pham, N'Toàn bộ cửa hàng') AS ten_san_pham,\n" +
                     "    ISNULL(kmct.gia_tri_giam, km.gia_tri_khuyen_mai) AS muc_giam_gia,\n" +
                     "    km.loai_khuyen_mai\n" +
                     "FROM khuyen_mai km\n" +
                     "LEFT JOIN khuyen_mai_san_pham_chi_tiet kmct ON km.ma_khuyen_mai = kmct.ma_khuyen_mai\n" +
                     "LEFT JOIN san_pham_chi_tiet spct ON kmct.ma_san_pham_chi_tiet = spct.ma_san_pham_chi_tiet\n" +
                     "LEFT JOIN san_pham sp ON spct.ma_san_pham = sp.ma_san_pham";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                KhuyenMaiViewModel_ngu km = new KhuyenMaiViewModel_ngu(
                    rs.getString("ma_khuyen_mai"),
                    rs.getString("ten_khuyen_mai"),
                    rs.getDate("ngay_bat_dau"),
                    rs.getDate("ngay_ket_thuc"),
                    rs.getString("ten_san_pham"),
                    rs.getDouble("muc_giam_gia"),
                    rs.getString("loai_khuyen_mai")
                );
                list.add(km);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}
