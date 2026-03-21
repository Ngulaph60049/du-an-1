/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao.impl;

import entity.*;
import java.util.List;
import util.*;

/**
 *
 * @author ADMIN
 */
public class SanPhamDAOImpl implements SanPhamDAO_1 {

    // Lấy tất cả sản phẩm
    private final String SQL_SELECT_ALL = "SELECT "
            + "ma_san_pham AS MaSanPham, "
            + "ten_san_pham AS TenSanPham, "
            + "ma_thuong_hieu AS MaThuongHieu, "
            + "ma_chat_lieu AS MaChatLieu, "
            + "gia_ban_le AS GiaBanLe, "
            + "trang_thai AS TrangThai, "
            + "so_luong AS SoLuong "
            + "FROM san_pham";

    private final String SQL_SELECT_BY_ID = SQL_SELECT_ALL + " WHERE ma_san_pham = ?";

    // Thêm mới sản phẩm
    private final String SQL_INSERT
            = "INSERT INTO san_pham (ma_san_pham, ten_san_pham, ma_thuong_hieu, ma_chat_lieu, gia_ban_le, trang_thai, so_luong) "
            + "VALUES (?, ?, ?, ?, ?, ?, ?)";

    // Cập nhật sản phẩm
    private final String SQL_UPDATE
            = "UPDATE san_pham SET ten_san_pham = ?, ma_thuong_hieu = ?, ma_chat_lieu = ?, gia_ban_le = ?, trang_thai = ?, so_luong = ? "
            + "WHERE ma_san_pham = ?";

    // Xóa sản phẩm
    private final String SQL_DELETE = "DELETE FROM san_pham WHERE ma_san_pham = ?";

    @Override
    public SanPham create(SanPham entity) {
        XJdbc.executeUpdate(SQL_INSERT,
                entity.getMaSanPham(),
                entity.getTenSanPham(),
                entity.getMaThuongHieu(),
                entity.getMaChatLieu(),
                entity.getGiaBanLe(),
                entity.getTrangThai(),
                entity.getSoLuong()
        );
        return entity;
    }

    @Override
    public void update(SanPham entity) {
        XJdbc.executeUpdate(SQL_UPDATE,
                entity.getTenSanPham(),
                entity.getMaThuongHieu(),
                entity.getMaChatLieu(),
                entity.getGiaBanLe(),
                entity.getTrangThai(),
                entity.getSoLuong(),
                entity.getMaSanPham()
        );
    }

    @Override
    public void deleteById(String id) {
        XJdbc.executeUpdate(SQL_DELETE, id);
    }

    @Override
    public List<SanPham> findAll() {
        return XQuery.getBeanList(SanPham.class, SQL_SELECT_ALL);
    }

    @Override
    public SanPham findById(String id) {
        return XQuery.getSingleBean(SanPham.class, SQL_SELECT_BY_ID, id);
    }

    @Override
    public List<SanPham> findByKeyword(String keyword) {
        // Nếu muốn tìm theo tên, bạn cần thêm WHERE vào SQL
        String sql = SQL_SELECT_ALL + " WHERE ten_san_pham LIKE ?";
        return XQuery.getBeanList(SanPham.class, sql, "%" + keyword + "%");
    }
}
