/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao.impl;

/**
 *
 * @author LE ANH NGU
 */
import entity.ProductDetailDisplay;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import util.XJdbc;

public class SanPhamChiTietDAO_ngu {
    private final String SELECT_ALL_SQL = """
        SELECT
            spct.ma_san_pham_chi_tiet,
            sp.ten_san_pham,
            ms.ten_mau,
            kc.ten_kich_co,
            sp.gia_ban_le,      -- Lấy giá bán từ bảng san_pham
            spct.so_luong_ton   -- Lấy số lượng tồn từ bảng san_pham_chi_tiet
        FROM san_pham_chi_tiet spct
        JOIN san_pham sp ON spct.ma_san_pham = sp.ma_san_pham
        JOIN mau_sac ms ON spct.ma_mau = ms.ma_mau
        JOIN kich_co kc ON spct.ma_kich_co = kc.ma_kich_co
    """;

    public List<ProductDetailDisplay> selectAll() {
        List<ProductDetailDisplay> list = new ArrayList<>();
        try (ResultSet rs = XJdbc.executeQuery(SELECT_ALL_SQL)) {
            while (rs.next()) {
                ProductDetailDisplay item = new ProductDetailDisplay();
                item.setMaSPCT(rs.getString("ma_san_pham_chi_tiet"));
                item.setTenSanPham(rs.getString("ten_san_pham"));
                item.setTenMau(rs.getString("ten_mau"));
                item.setTenKichCo(rs.getString("ten_kich_co"));
                
                // Sử dụng getBigDecimal cho cột giá tiền (DECIMAL trong SQL)
                item.setGiaBan(rs.getBigDecimal("gia_ban_le")); 
                item.setSoLuongTon(rs.getInt("so_luong_ton"));
                
                list.add(item);
            }
        } catch (SQLException e) {
            System.err.println("Lỗi truy vấn SanPhamChiTietDAO: " + e.getMessage());
            e.printStackTrace();
        }
        return list;
    }
}
