package dao.impl;

import entity.NhanVien_Hoang;
import java.sql.Date;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import util.XJdbc;

public class NhanVienDAO_Impl_Hoang implements NhanVien_DAO_Hoang {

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
    public NhanVien_Hoang create(NhanVien_Hoang entity) {
        // LocalDate -> java.sql.Date (null-safe)
        Date sqlNgaySinh = (entity.getNgaySinh() != null) ? Date.valueOf(entity.getNgaySinh()) : null;

        Object[] data = new Object[]{
            entity.getMaNhanVien(),
            entity.getTenNhanVien(),
            entity.getGioiTinh(),
            sqlNgaySinh,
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
    public void update(NhanVien_Hoang entity) {
        Date sqlNgaySinh = (entity.getNgaySinh() != null) ? Date.valueOf(entity.getNgaySinh()) : null;

        Object[] data = new Object[]{
            entity.getTenNhanVien(),
            entity.getGioiTinh(),
            sqlNgaySinh,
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
    public List<NhanVien_Hoang> findAll() {
        List<NhanVien_Hoang> list = new ArrayList<>();
        ResultSet rs = null;
        try {
            rs = XJdbc.executeQuery(sqlFillAll);
            while (rs.next()) {
                list.add(mapResultSetToNhanVien(rs));
            }
        } catch (SQLException ex) {
            throw new RuntimeException(ex);
        } finally {
            if (rs != null) {
                try {
                    Statement stmt = rs.getStatement();
                    rs.close();
                    if (stmt != null) stmt.close();
                } catch (SQLException e) { /* ignore */ }
            }
        }
        return list;
    }

    @Override
    public NhanVien_Hoang findById(String maNhanVien) {
        ResultSet rs = null;
        try {
            rs = XJdbc.executeQuery(sqlSelectById, maNhanVien);
            if (rs.next()) {
                return mapResultSetToNhanVien(rs);
            }
            return null;
        } catch (SQLException ex) {
            throw new RuntimeException(ex);
        } finally {
            if (rs != null) {
                try {
                    Statement stmt = rs.getStatement();
                    rs.close();
                    if (stmt != null) stmt.close();
                } catch (SQLException e) { /* ignore */ }
            }
        }
    }

    @Override
    public List<NhanVien_Hoang> findByName(String name) {
        List<NhanVien_Hoang> list = new ArrayList<>();
        ResultSet rs = null;
        try {
            rs = XJdbc.executeQuery(sqlSelectByName, "%" + name + "%");
            while (rs.next()) {
                list.add(mapResultSetToNhanVien(rs));
            }
        } catch (SQLException ex) {
            throw new RuntimeException(ex);
        } finally {
            if (rs != null) {
                try {
                    Statement stmt = rs.getStatement();
                    rs.close();
                    if (stmt != null) stmt.close();
                } catch (SQLException e) { /* ignore */ }
            }
        }
        return list;
    }

    private NhanVien_Hoang mapResultSetToNhanVien(ResultSet rs) throws SQLException {
        // Lấy các cột theo alias trong SQL (MaNhanVien, TenNhanVien, NgaySinh, ...)
        String ma = rs.getString("MaNhanVien");
        String ten = rs.getString("TenNhanVien");
        String gioiTinh = rs.getString("GioiTinh");

        java.sql.Date sqlDate = rs.getDate("NgaySinh"); // có thể null
        LocalDate ngaySinh = (sqlDate != null) ? sqlDate.toLocalDate() : null;

        String diaChi = rs.getString("DiaChi");
        String sdt = rs.getString("SoDienThoai");
        String tenDn = rs.getString("TenDangNhap");
        String mk = rs.getString("MatKhau");

        // Trang thai có thể trả về Boolean hoặc số, dùng getObject để an toàn
        Object ttObj = rs.getObject("TrangThaiTaiKhoan");
        Boolean trangThai = null;
        if (ttObj != null) {
            if (ttObj instanceof Boolean) {
                trangThai = (Boolean) ttObj;
            } else if (ttObj instanceof Number) {
                trangThai = ((Number) ttObj).intValue() != 0;
            } else {
                // fallback parse
                trangThai = Boolean.parseBoolean(ttObj.toString());
            }
        }

        // Sử dụng constructor phù hợp với entity của bạn
        NhanVien_Hoang nv = new NhanVien_Hoang();
        nv.setMaNhanVien(ma);
        nv.setTenNhanVien(ten);
        nv.setGioiTinh(gioiTinh);
        nv.setNgaySinh(ngaySinh);
        nv.setDiaChi(diaChi);
        nv.setSoDienThoai(sdt);
        nv.setTenDangNhap(tenDn);
        nv.setMatKhau(mk);
        nv.setTrangThaiTaiKhoan(trangThai);

        return nv;
    }

    public boolean isSoDienThoaiTonTai(String sdt) {
        String sql = "SELECT COUNT(*) FROM nhan_vien WHERE so_dien_thoai = ?";
        Object result = XJdbc.getValue(sql, sdt);
        int count = (result == null) ? 0 : Integer.parseInt(result.toString());
        return count > 0;
    }

    public boolean isTaiKhoanTonTai(String taiKhoan) {
        String sql = "SELECT COUNT(*) FROM nhan_vien WHERE ten_dang_nhap = ?";
        Object result = XJdbc.getValue(sql, taiKhoan);
        int count = (result == null) ? 0 : Integer.parseInt(result.toString());
        return count > 0;
    }

    public boolean isMaNhanVienTonTai(String maNV) {
        String sql = "SELECT COUNT(*) FROM nhan_vien WHERE ma_nhan_vien = ?";
        Object result = XJdbc.getValue(sql, maNV);
        int count = (result == null) ? 0 : Integer.parseInt(result.toString());
        return count > 0;
    }

}
