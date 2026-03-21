/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao.impl;


import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import entity.DoanhThuThoiGian;
import entity.LichSuBanHang;
import entity.ThongKeNhanVien;
import entity.ThongKeSanPham;
import util.DBConnection;

public class ThongKeDAO {

    // 1. Doanh thu theo ngày trong khoảng
    public List<DoanhThuThoiGian> getDoanhThuTheoNgay(Date tuNgay, Date denNgay) {
        List<DoanhThuThoiGian> list = new ArrayList<>();
        String sql = """
                SELECT ngay_lap AS ngay,
                       SUM(tong_thanh_toan) AS doanh_thu
                FROM hoa_don
                WHERE ngay_lap BETWEEN ? AND ?
                  AND trang_thai_thanh_toan = N'Đã thanh toán'
                GROUP BY ngay_lap
                ORDER BY ngay_lap
                """;
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDate(1, tuNgay);
            ps.setDate(2, denNgay);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Date ngay = rs.getDate("ngay");
                    double doanhThu = rs.getDouble("doanh_thu");
                    list.add(new DoanhThuThoiGian(ngay, doanhThu));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // 2. Doanh thu theo tháng trong 1 năm
    public List<DoanhThuThoiGian> getDoanhThuTheoThang(int nam) {
        List<DoanhThuThoiGian> list = new ArrayList<>();
        String sql = """
                SELECT YEAR(ngay_lap) AS nam,
                       MONTH(ngay_lap) AS thang,
                       SUM(tong_thanh_toan) AS doanh_thu
                FROM hoa_don
                WHERE YEAR(ngay_lap) = ?
                  AND trang_thai_thanh_toan = N'Đã thanh toán'
                GROUP BY YEAR(ngay_lap), MONTH(ngay_lap)
                ORDER BY thang
                """;
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, nam);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    int thang = rs.getInt("thang");
                    double doanhThu = rs.getDouble("doanh_thu");
                    list.add(new DoanhThuThoiGian(thang, nam, doanhThu));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // 3. Doanh thu theo năm
    public List<DoanhThuThoiGian> getDoanhThuTheoNam() {
        List<DoanhThuThoiGian> list = new ArrayList<>();
        String sql = """
                SELECT YEAR(ngay_lap) AS nam,
                       SUM(tong_thanh_toan) AS doanh_thu
                FROM hoa_don
                WHERE trang_thai_thanh_toan = N'Đã thanh toán'
                GROUP BY YEAR(ngay_lap)
                ORDER BY nam
                """;
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                int nam = rs.getInt("nam");
                double doanhThu = rs.getDouble("doanh_thu");
                list.add(new DoanhThuThoiGian(nam, doanhThu));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // 4. Thống kê sản phẩm theo năm (full list)
    public List<ThongKeSanPham> getThongKeSanPhamTheoNam(int nam) {
        List<ThongKeSanPham> list = new ArrayList<>();
        String sql = """
                SELECT
                    sp.ma_san_pham,
                    sp.ten_san_pham,
                    SUM(ct.so_luong) AS tong_so_luong,
                    SUM(ISNULL(ct.don_gia_sau_giam_san_pham, ct.don_gia_ban) * ct.so_luong) AS doanh_thu
                FROM chi_tiet_hoa_don ct
                JOIN hoa_don hd ON ct.ma_hoa_don = hd.ma_hoa_don
                JOIN san_pham_chi_tiet spct ON ct.ma_san_pham_chi_tiet = spct.ma_san_pham_chi_tiet
                JOIN san_pham sp ON spct.ma_san_pham = sp.ma_san_pham
                WHERE hd.trang_thai_thanh_toan = N'Đã thanh toán'
                  AND YEAR(hd.ngay_lap) = ?
                GROUP BY sp.ma_san_pham, sp.ten_san_pham
                ORDER BY doanh_thu DESC
                """;
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, nam);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    String maSP = rs.getString("ma_san_pham");
                    String tenSP = rs.getString("ten_san_pham");
                    int soLuong = rs.getInt("tong_so_luong");
                    double doanhThu = rs.getDouble("doanh_thu");
                    list.add(new ThongKeSanPham(maSP, tenSP, soLuong, doanhThu));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // 5. Top N sản phẩm bán chạy (theo số lượng, tuỳ chọn lọc theo năm)
    public List<ThongKeSanPham> getTopSanPhamBanChay(int topN, Integer nam) {
        List<ThongKeSanPham> list = new ArrayList<>();

        StringBuilder sb = new StringBuilder();
        sb.append("""
                SELECT TOP (?)
                    sp.ma_san_pham,
                    sp.ten_san_pham,
                    SUM(ct.so_luong) AS tong_so_luong,
                    SUM(ISNULL(ct.don_gia_sau_giam_san_pham, ct.don_gia_ban) * ct.so_luong) AS doanh_thu
                FROM chi_tiet_hoa_don ct
                JOIN hoa_don hd ON ct.ma_hoa_don = hd.ma_hoa_don
                JOIN san_pham_chi_tiet spct ON ct.ma_san_pham_chi_tiet = spct.ma_san_pham_chi_tiet
                JOIN san_pham sp ON spct.ma_san_pham = sp.ma_san_pham
                WHERE hd.trang_thai_thanh_toan = N'Đã thanh toán'
                """);
        if (nam != null) {
            sb.append(" AND YEAR(hd.ngay_lap) = ? ");
        }
        sb.append("""
                GROUP BY sp.ma_san_pham, sp.ten_san_pham
                ORDER BY tong_so_luong DESC
                """);

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sb.toString())) {

            ps.setInt(1, topN);
            if (nam != null) {
                ps.setInt(2, nam);
            }

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    String maSP = rs.getString("ma_san_pham");
                    String tenSP = rs.getString("ten_san_pham");
                    int soLuong = rs.getInt("tong_so_luong");
                    double doanhThu = rs.getDouble("doanh_thu");
                    list.add(new ThongKeSanPham(maSP, tenSP, soLuong, doanhThu));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // 6. Thống kê hiệu suất nhân viên theo năm
    public List<ThongKeNhanVien> getThongKeNhanVienTheoNam(int nam) {
        List<ThongKeNhanVien> list = new ArrayList<>();
        String sql = """
                SELECT
                    nv.ma_nhan_vien,
                    nv.ten_nhan_vien,
                    COUNT(DISTINCT hd.ma_hoa_don) AS so_hoa_don,
                    SUM(ct.so_luong) AS tong_so_luong_ban,
                    SUM(hd.tong_thanh_toan) AS tong_doanh_thu
                FROM hoa_don hd
                JOIN nhan_vien nv ON hd.ma_nhan_vien = nv.ma_nhan_vien
                JOIN chi_tiet_hoa_don ct ON hd.ma_hoa_don = ct.ma_hoa_don
                WHERE hd.trang_thai_thanh_toan = N'Đã thanh toán'
                  AND YEAR(hd.ngay_lap) = ?
                GROUP BY nv.ma_nhan_vien, nv.ten_nhan_vien
                ORDER BY tong_doanh_thu DESC
                """;
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, nam);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    String maNV = rs.getString("ma_nhan_vien");
                    String tenNV = rs.getString("ten_nhan_vien");
                    int soHD = rs.getInt("so_hoa_don");
                    int soLuong = rs.getInt("tong_so_luong_ban");
                    double doanhThu = rs.getDouble("tong_doanh_thu");

                    list.add(new ThongKeNhanVien(maNV, tenNV, soHD, soLuong, doanhThu));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // 7. Lịch sử bán hàng chi tiết, có phân trang
    public List<LichSuBanHang> getLichSuBanHang(int pageIndex, int pageSize) {
        List<LichSuBanHang> list = new ArrayList<>();

        String sql = """
                DECLARE @pageIndex INT = ?;
                DECLARE @pageSize INT = ?;

                SELECT
                    hd.ma_hoa_don,
                    hd.ngay_lap,
                    kh.ten_khach_hang,
                    nv.ten_nhan_vien,
                    sp.ten_san_pham,
                    ct.so_luong,
                    ISNULL(ct.don_gia_sau_giam_san_pham, ct.don_gia_ban) AS don_gia_ban,
                    ISNULL(ct.don_gia_sau_giam_san_pham, ct.don_gia_ban) * ct.so_luong AS thanh_tien
                FROM chi_tiet_hoa_don ct
                JOIN hoa_don hd ON ct.ma_hoa_don = hd.ma_hoa_don
                LEFT JOIN khach_hang kh ON hd.ma_khach_hang = kh.ma_khach_hang
                JOIN nhan_vien nv ON hd.ma_nhan_vien = nv.ma_nhan_vien
                JOIN san_pham_chi_tiet spct ON ct.ma_san_pham_chi_tiet = spct.ma_san_pham_chi_tiet
                JOIN san_pham sp ON spct.ma_san_pham = sp.ma_san_pham
                WHERE hd.trang_thai_thanh_toan = N'Đã thanh toán'
                ORDER BY hd.ngay_lap DESC, hd.ma_hoa_don
                OFFSET (@pageIndex - 1) * @pageSize ROWS
                FETCH NEXT @pageSize ROWS ONLY;
                """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, pageIndex);
            ps.setInt(2, pageSize);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    String maHD = rs.getString("ma_hoa_don");
                    Date ngayLap = rs.getDate("ngay_lap");
                    String tenKH = rs.getString("ten_khach_hang");
                    String tenNV = rs.getString("ten_nhan_vien");
                    String tenSP = rs.getString("ten_san_pham");
                    int soLuong = rs.getInt("so_luong");
                    double donGiaBan = rs.getDouble("don_gia_ban");
                    double thanhTien = rs.getDouble("thanh_tien");

                    list.add(new LichSuBanHang(maHD, ngayLap, tenKH, tenNV, tenSP, soLuong, donGiaBan, thanhTien));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}

