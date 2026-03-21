package dao.impl;

import entity.SanPhamChiTiet_Hoang;
import java.util.List;
import util.XJdbc;
import util.XQuery_Hoang;

public class SanPhamChiTietDAOImpl_Hoang {

    // SQL Select: Lấy dữ liệu bảng chi tiết
    // (Nếu muốn hiển thị tên Màu, tên Size trên bảng, bạn cần JOIN bảng hoặc xử lý ở View)
    // Ở đây tôi lấy dữ liệu gốc cho đơn giản và đúng với Entity
    final String SQL_SELECT_ALL = "SELECT * FROM san_pham_chi_tiet";
    final String SQL_SELECT_BY_ID = "SELECT * FROM san_pham_chi_tiet WHERE ma_san_pham_chi_tiet = ?";
    
    final String SQL_INSERT = "INSERT INTO san_pham_chi_tiet "
            + "(ma_san_pham_chi_tiet, ma_san_pham, so_luong_ton, ma_kich_co, ma_mau, ma_kieu_dang, ma_kieu_khoa, ma_cong_dung, ma_vach) "
            + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
            
    final String SQL_UPDATE = "UPDATE san_pham_chi_tiet SET "
            + "ma_san_pham=?, so_luong_ton=?, ma_kich_co=?, ma_mau=?, ma_kieu_dang=?, ma_kieu_khoa=?, ma_cong_dung=?, ma_vach=? "
            + "WHERE ma_san_pham_chi_tiet=?";
            
    final String SQL_DELETE = "DELETE FROM san_pham_chi_tiet WHERE ma_san_pham_chi_tiet=?";

    public List<SanPhamChiTiet_Hoang> findAll() {
        return XQuery_Hoang.getBeanList(SanPhamChiTiet_Hoang.class, SQL_SELECT_ALL);
    }
    
    // Tìm chi tiết theo Mã Sản Phẩm (Để lọc khi chọn bên tab Sản Phẩm)
    public List<SanPhamChiTiet_Hoang> findByMaSanPham(String maSP) {
        String sql = "SELECT * FROM san_pham_chi_tiet WHERE ma_san_pham = ?";
        return XQuery_Hoang.getBeanList(SanPhamChiTiet_Hoang.class, sql, maSP);
    }

    public SanPhamChiTiet_Hoang findById(String id) {
        return XQuery_Hoang.getSingleBean(SanPhamChiTiet_Hoang.class, SQL_SELECT_BY_ID, id);
    }

    public void create(SanPhamChiTiet_Hoang spct) {
        XJdbc.executeUpdate(SQL_INSERT,
                spct.getMaSanPhamChiTiet(),
                spct.getMaSanPham(),
                spct.getSoLuongTon(),
                spct.getMaKichCo(),
                spct.getMaMau(),
                spct.getMaKieuDang(),
                spct.getMaKieuKhoa(),
                spct.getMaCongDung(),
                spct.getMaVach()
        );
    }

    public void update(SanPhamChiTiet_Hoang spct) {
        XJdbc.executeUpdate(SQL_UPDATE,
                spct.getMaSanPham(),
                spct.getSoLuongTon(),
                spct.getMaKichCo(),
                spct.getMaMau(),
                spct.getMaKieuDang(),
                spct.getMaKieuKhoa(),
                spct.getMaCongDung(),
                spct.getMaVach(),
                spct.getMaSanPhamChiTiet()
        );
    }

    public void delete(String id) {
        XJdbc.executeUpdate(SQL_DELETE, id);
    }
}