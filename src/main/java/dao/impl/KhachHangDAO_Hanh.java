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

public class KhachHangDAO_Hanh {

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

// Trong file KhachHangDAO_Hanh.java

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
        
        // 1. gioi_tinh
        if (kh.getGioiTinh() == null) ps.setNull(3, java.sql.Types.NVARCHAR);
        else ps.setNString(3, kh.getGioiTinh());
        
        // 2. ngay_sinh
        if (kh.getNgaySinh() == null) ps.setNull(4, java.sql.Types.DATE);
        else ps.setDate(4, new java.sql.Date(kh.getNgaySinh().getTime()));
        
        // ⭐ 3. so_dien_thoai (SỬA: Thay NULL bằng chuỗi rỗng "" để tránh lỗi UNIQUE KEY)
        String sdt = kh.getSoDienThoai();
        if (sdt == null || sdt.trim().isEmpty()) {
            ps.setString(5, ""); // Gửi chuỗi rỗng thay vì NULL
        } else {
            ps.setString(5, sdt);
        }
        
        // ⭐ 4. thu_dien_tu (SỬA: Thay NULL bằng chuỗi rỗng "" để tránh lỗi UNIQUE KEY)
        String email = kh.getThuDienTu();
        if (email == null || email.trim().isEmpty()) {
            ps.setString(6, ""); // Gửi chuỗi rỗng thay vì NULL
        } else {
            ps.setString(6, email);
        }
        
        // 5. dia_chi
        if (kh.getDiaChi() == null) ps.setNull(7, java.sql.Types.NVARCHAR);
        else ps.setNString(7, kh.getDiaChi());
        
        // 6. diem_tich_luy
        ps.setInt(8, kh.getDiemTichLuy());

        return ps.executeUpdate() > 0;

    } catch (Exception e) {
        e.printStackTrace();
        return false;
    }
}
// Trong file KhachHangDAO_Hanh.java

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
        
        // 1. gioi_tinh
        if (kh.getGioiTinh() == null) ps.setNull(2, java.sql.Types.NVARCHAR);
        else ps.setNString(2, kh.getGioiTinh());
        
        // 2. ngay_sinh (đã có)
        if (kh.getNgaySinh() == null) ps.setNull(3, java.sql.Types.DATE);
        else ps.setDate(3, new java.sql.Date(kh.getNgaySinh().getTime()));
        
        // ⭐ 3. so_dien_thoai (SỬA: Thay NULL bằng chuỗi rỗng "" để tránh lỗi UNIQUE KEY)
        String sdt = kh.getSoDienThoai();
        if (sdt == null || sdt.trim().isEmpty()) {
            ps.setString(4, ""); // Gửi chuỗi rỗng thay vì NULL
        } else {
            ps.setString(4, sdt);
        }
        
        // ⭐ 4. thu_dien_tu (SỬA: Thay NULL bằng chuỗi rỗng "" để tránh lỗi UNIQUE KEY)
        String email = kh.getThuDienTu();
        if (email == null || email.trim().isEmpty()) {
            ps.setString(5, ""); // Gửi chuỗi rỗng thay vì NULL
        } else {
            ps.setString(5, email);
        }
        
        // 5. dia_chi
        if (kh.getDiaChi() == null) ps.setNull(6, java.sql.Types.NVARCHAR);
        else ps.setNString(6, kh.getDiaChi());
        
        // 6. diem_tich_luy
        ps.setInt(7, kh.getDiemTichLuy());
        
        // 7. ma_khach_hang (WHERE)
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
// Chữ 'a' thừa ở cuối file đã được xóa
}