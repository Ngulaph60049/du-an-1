package dao.impl;

import entity.NhanVien;
import java.util.List;
import util.XJdbc;
import util.XQuery;

public class NhanVienDAO_Impl implements NhanVien_DAO {

    // Các câu SQL
    private final String sqlFillAll = "SELECT "
            + "ma_nhan_vien AS MaNhanVien, "
            + "ten_nhan_vien AS TenNhanVien, "
            + "gioi_tinh AS GioiTinh, "
            + "ngay_sinh AS NgaySinh, "
            + "dia_chi AS DiaChi, "
            + "so_dien_thoai AS SoDienThoai, "
            + "ten_dang_nhap AS TenDangNhap, "
            + "mat_khau AS MatKhau, "
            + "trang_thai_tai_khoan AS TrangThaiTaiKhoan "
            + "FROM nhan_vien";

    private final String sqlSelectById = "SELECT "
            + "ma_nhan_vien AS MaNhanVien, "
            + "ten_nhan_vien AS TenNhanVien, "
            + "gioi_tinh AS GioiTinh, "
            + "ngay_sinh AS NgaySinh, "
            + "dia_chi AS DiaChi, "
            + "so_dien_thoai AS SoDienThoai, "
            + "ten_dang_nhap AS TenDangNhap, "
            + "mat_khau AS MatKhau, "
            + "trang_thai_tai_khoan AS TrangThaiTaiKhoan "
            + "FROM nhan_vien WHERE ma_nhan_vien = ?";

    private final String sqlSelectByName = "SELECT "
            + "ma_nhan_vien AS MaNhanVien, "
            + "ten_nhan_vien AS TenNhanVien, "
            + "gioi_tinh AS GioiTinh, "
            + "ngay_sinh AS NgaySinh, "
            + "dia_chi AS DiaChi, "
            + "so_dien_thoai AS SoDienThoai, "
            + "ten_dang_nhap AS TenDangNhap, "
            + "mat_khau AS MatKhau, "
            + "trang_thai_tai_khoan AS TrangThaiTaiKhoan "
            + "FROM nhan_vien WHERE ten_nhan_vien LIKE ?";

    private final String sqlCreate = "INSERT INTO nhan_vien (ma_nhan_vien, ten_nhan_vien, gioi_tinh, ngay_sinh, dia_chi, so_dien_thoai, ten_dang_nhap, mat_khau, trang_thai_tai_khoan) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
    private final String sqlUpdate = "UPDATE nhan_vien SET ten_nhan_vien=?, gioi_tinh=?, ngay_sinh=?, dia_chi=?, so_dien_thoai=?, ten_dang_nhap=?, mat_khau=?, trang_thai_tai_khoan=? WHERE ma_nhan_vien=?";
    private final String sqlDelete = "DELETE FROM nhan_vien WHERE ma_nhan_vien = ?";

    @Override
    public NhanVien create(NhanVien entity) {
        Object[] data = new Object[]{
            entity.getMaNhanVien(),
            entity.getTenNhanVien(),
            entity.getGioiTinh(),
            entity.getNgaySinh(),
            entity.getDiaChi(),
            entity.getSoDienThoai(),
            entity.getTenDangNhap(),
            entity.getMatKhau(),
            entity.getTrangThaiTaiKhoan()
        };
        XJdbc.executeUpdate(sqlCreate, data);
        return entity;
    }

    @Override
    public void update(NhanVien entity) {
        Object[] data = new Object[]{
            entity.getTenNhanVien(),
            entity.getGioiTinh(),
            entity.getNgaySinh(),
            entity.getDiaChi(),
            entity.getSoDienThoai(),
            entity.getTenDangNhap(),
            entity.getMatKhau(),
            entity.getTrangThaiTaiKhoan(),
            entity.getMaNhanVien()
        };
        XJdbc.executeUpdate(sqlUpdate, data);
    }

    @Override
    public void deleteById(String maNhanVien) {
        XJdbc.executeUpdate(sqlDelete, maNhanVien);
    }

    @Override
    public List<NhanVien> findAll() {
        return XQuery.getBeanList(NhanVien.class, sqlFillAll);
    }

    @Override
    public NhanVien findById(String maNhanVien) {
        return XQuery.getSingleBean(NhanVien.class, sqlSelectById, maNhanVien);
    }

    @Override
    public List<NhanVien> findByName(String name) {
        return XQuery.getBeanList(NhanVien.class, sqlSelectByName, "%" + name + "%");
    }
}
