/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao.impl;


import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import entity.KhachHangEntity;
import util.DBConnection;

public class KhachHangDAO_HoangAnh {

    public List<KhachHangEntity> selectAll() {
        List<KhachHangEntity> list = new ArrayList<>();
        String sql = "SELECT * FROM khach_hang";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                KhachHangEntity kh = new KhachHangEntity(
                        rs.getString("ma_khach_hang"),
                        rs.getNString("ten_khach_hang"),
                        rs.getNString("gioi_tinh"),
                        rs.getDate("ngay_sinh"),
                        rs.getString("so_dien_thoai"),
                        rs.getString("thu_dien_tu"),
                        rs.getNString("dia_chi"),
                        rs.getInt("diem_tich_luy")
                );
                list.add(kh);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean insert(KhachHangEntity kh) {
        String sql = """
            INSERT INTO khach_hang
            (ma_khach_hang, ten_khach_hang, gioi_tinh, ngay_sinh,
             so_dien_thoai, thu_dien_tu, dia_chi, diem_tich_luy)
            VALUES (?,?,?,?,?,?,?,?)
            """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, kh.getMaKH());
            ps.setNString(2, kh.getTenKH());
            ps.setNString(3, kh.getGioiTinh());
            ps.setDate(4, kh.getNgaySinh() == null ? null : new java.sql.Date(kh.getNgaySinh().getTime()));
            ps.setString(5, kh.getSoDienThoai());
            ps.setString(6, kh.getThuDienTu());
            ps.setNString(7, kh.getDiaChi());
            ps.setInt(8, kh.getDiemTichLuy());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean update(KhachHangEntity kh) {
        String sql = """
            UPDATE khach_hang
            SET ten_khach_hang=?, gioi_tinh=?, ngay_sinh=?, 
                so_dien_thoai=?, thu_dien_tu=?, dia_chi=?, diem_tich_luy=?
            WHERE ma_khach_hang=?
            """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setNString(1, kh.getTenKH());
            ps.setNString(2, kh.getGioiTinh());
            ps.setDate(3, kh.getNgaySinh() == null ? null : new java.sql.Date(kh.getNgaySinh().getTime()));
            ps.setString(4, kh.getSoDienThoai());
            ps.setString(5, kh.getThuDienTu());
            ps.setNString(6, kh.getDiaChi());
            ps.setInt(7, kh.getDiemTichLuy());
            ps.setString(8, kh.getMaKH());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean delete(String maKH) {
        String sql = "DELETE FROM khach_hang WHERE ma_khach_hang=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, maKH);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<KhachHangEntity> search(String keyword) {
    List<KhachHangEntity> list = new ArrayList<>();
    String sql = """
        SELECT * FROM khach_hang
        WHERE ma_khach_hang LIKE ?
           OR ten_khach_hang LIKE ?
           OR so_dien_thoai LIKE ?
        """;

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        String kw = "%" + keyword + "%";
        ps.setString(1, kw);
        ps.setNString(2, kw);
        ps.setString(3, kw);

        try (ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                KhachHangEntity kh = new KhachHangEntity(
                        rs.getString("ma_khach_hang"),
                        rs.getNString("ten_khach_hang"),
                        rs.getNString("gioi_tinh"),
                        rs.getDate("ngay_sinh"),
                        rs.getString("so_dien_thoai"),
                        rs.getString("thu_dien_tu"),
                        rs.getNString("dia_chi"),
                        rs.getInt("diem_tich_luy")
                );
                list.add(kh);
            }
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return list;
}

}

