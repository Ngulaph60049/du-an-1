package dao.impl;

import entity.SanPhamChiTiet;
import java.util.List;
import util.XJdbc;
import util.XQuery;

public class SanPhamChiTietDAOImpl implements SanPhamChiTietDAO_1 {

    private final String SQL_FIND_ALL =
        "SELECT ma_san_pham_chi_tiet AS MaSanPhamChiTiet, " +
        "ma_san_pham AS MaSanPham, " +
        "ma_kich_co AS MaKichCo, " +
        "ma_mau AS MaMau, " +
        "ma_kieu_dang AS MaKieuDang, " +
        "ma_kieu_khoa AS MaKieuKhoa, " +
        "ma_cong_dung AS MaCongDung, " +
        "so_luong_ton AS SoLuongTon, " +
        "ma_vach AS MaVach " +
        "FROM san_pham_chi_tiet";

    private final String SQL_FIND_BY_ID = SQL_FIND_ALL + " WHERE ma_san_pham_chi_tiet = ?";
    private final String SQL_FIND_BY_SANPHAM = SQL_FIND_ALL + " WHERE ma_san_pham = ?";

    private final String SQL_INSERT =
        "INSERT INTO san_pham_chi_tiet (ma_san_pham_chi_tiet, ma_san_pham, ma_kich_co, ma_mau, " +
        "ma_kieu_dang, ma_kieu_khoa, ma_cong_dung, so_luong_ton, ma_vach) " +
        "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

    private final String SQL_UPDATE =
        "UPDATE san_pham_chi_tiet SET ma_kich_co = ?, ma_mau = ?, ma_kieu_dang = ?, " +
        "ma_kieu_khoa = ?, ma_cong_dung = ?, so_luong_ton = ?, ma_vach = ? " +
        "WHERE ma_san_pham_chi_tiet = ?";

    private final String SQL_DELETE =
        "DELETE FROM san_pham_chi_tiet WHERE ma_san_pham_chi_tiet = ?";

    @Override
    public SanPhamChiTiet create(SanPhamChiTiet entity) {
        XJdbc.executeUpdate(SQL_INSERT,
            entity.getMaSanPhamChiTiet(),
            entity.getMaSanPham(),
            entity.getMaKichCo(),
            entity.getMaMau(),
            entity.getMaKieuDang(),
            entity.getMaKieuKhoa(),
            entity.getMaCongDung(),
            entity.getSoLuongTon(),
            entity.getMaVach()
        );
        return entity;
    }

    @Override
    public void update(SanPhamChiTiet entity) {
        XJdbc.executeUpdate(SQL_UPDATE,
            entity.getMaKichCo(),
            entity.getMaMau(),
            entity.getMaKieuDang(),
            entity.getMaKieuKhoa(),
            entity.getMaCongDung(),
            entity.getSoLuongTon(),
            entity.getMaVach(),
            entity.getMaSanPhamChiTiet()
        );
    }

    @Override
    public void deleteById(String id) {
        XJdbc.executeUpdate(SQL_DELETE, id);
    }

    @Override
    public List<SanPhamChiTiet> findAll() {
        return XQuery.getBeanList(SanPhamChiTiet.class, SQL_FIND_ALL);
    }

    @Override
    public SanPhamChiTiet findById(String id) {
        return XQuery.getSingleBean(SanPhamChiTiet.class, SQL_FIND_BY_ID, id);
    }

    @Override
    public List<SanPhamChiTiet> findByMaSanPham(String maSanPham) {
        return XQuery.getBeanList(SanPhamChiTiet.class, SQL_FIND_BY_SANPHAM, maSanPham);
    }
}
