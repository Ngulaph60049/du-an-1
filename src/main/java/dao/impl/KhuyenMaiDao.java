/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao.impl;

import entity.KhuyenMai;
import static java.nio.file.Files.list;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;
import util.XJdbc;
import java.sql.*;
import java.util.ArrayList;

/**
 *
 * @author LE ANH NGU
 */
public class KhuyenMaiDao {
    String sql ="select * from khuyen_mai";
    // SQL cho chức năng LƯU (Tạo mới) - Ứng với nút 'Lưu'
    String INSERT_SQL = "INSERT INTO khuyen_mai (ma_khuyen_mai, ten_khuyen_mai, ngay_bat_dau, ngay_ket_thuc, ten_san_pham, muc_giam_gia, trang_thai) VALUES (?, ?, ?, ?, ?, ?, ?)";
    
    // SQL cho chức năng CẬP NHẬT - Ứng với nút 'Cập nhật'
    String UPDATE_SQL = "UPDATE khuyen_mai SET ten_khuyen_mai = ?, ngay_bat_dau = ?, ngay_ket_thuc = ?, ten_san_pham = ?, muc_giam_gia = ?, trang_thai = ? WHERE ma_khuyen_mai = ?";
    
    // SQL cho chức năng XÓA - Ứng với nút 'Xóa'
    String DELETE_SQL = "DELETE FROM khuyen_mai WHERE ma_khuyen_mai = ?";
    
    public List<KhuyenMai> getAll(){
         List<KhuyenMai> list = new ArrayList<>();
        try (Connection con = XJdbc.openConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()){
            while(rs.next()){
                KhuyenMai km = new KhuyenMai(
                    rs.getString("ma_khuyen_mai"),
                    rs.getString("ten_khuyen_mai"),
                    rs.getDate("ngay_bat_dau"),
                    rs.getDate("ngay_ket_thuc"),
                    rs.getString("ten_san_pham"),
                    rs.getDouble("muc_giam_gia"),
                    rs.getString("trang_thai")
                );
                list.add(km);
            }
        }catch(Exception e){
            e.printStackTrace();
        }
        return list;
          
    }

    
    
    // Phương thức chung để thực thi các câu lệnh INSERT, UPDATE, DELETE
    public int executeUpdate(String sql, Object... args) {
        try (Connection con = XJdbc.openConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            // Thiết lập tham số cho câu lệnh SQL
            for (int i = 0; i < args.length; i++) {
                ps.setObject(i + 1, args[i]);
            }
            return ps.executeUpdate(); // Trả về số lượng bản ghi bị ảnh hưởng
        } catch (Exception e) {
            e.printStackTrace();
            return 0; // Trả về 0 nếu thất bại
        }
    }

    // --- 1. HÀM THÊM MỚI (Nút LƯU) ---
    public int insert(KhuyenMai kmMoi) {
        return executeUpdate(
            INSERT_SQL,
            kmMoi.getMa_khuyen_mai(),
            kmMoi.getTen_khuyen_mai(),
            kmMoi.getNgay_bat_dau(),
            kmMoi.getNgay_ket_thuc(),
            kmMoi.getTen_san_pham(),
            kmMoi.getMuc_giam_gia(),
            kmMoi.getTrang_thai()
        );
    }

    // --- 2. HÀM CẬP NHẬT (Nút CẬP NHẬT) ---
    public int update(KhuyenMai kmCapNhat) {
        return executeUpdate(
            UPDATE_SQL,
            kmCapNhat.getTen_khuyen_mai(),
            kmCapNhat.getNgay_bat_dau(),
            kmCapNhat.getNgay_ket_thuc(),
            kmCapNhat.getTen_san_pham(),
            kmCapNhat.getMuc_giam_gia(),
            kmCapNhat.getTrang_thai(),
            kmCapNhat.getMa_khuyen_mai() // Tham số cho mệnh đề WHERE
        );
    }
    
    // --- 3. HÀM XÓA (Nút XÓA) ---
    public int delete(String maKMCanXoa) {
        return executeUpdate(DELETE_SQL, maKMCanXoa);
    }
    
    
}
