package dao.impl;

import entity.NhanVien_Vanh;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException; 
import java.util.Date; 
import util.DBConnection; 

/**
 * Lớp Data Access Object (DAO) xử lý truy vấn kiểm tra đăng nhập Nhân Viên
 */
public class DangNhapDAO {
    
    // Đảm bảo phương thức là static nếu bạn gọi nó trực tiếp qua tên lớp trong view
    public static NhanVien_Vanh checkLoginAndGetUser(String username, String password) {
        
        // SỬA LỖI: Đổi tên bảng từ 'NhanVien' sang 'nhan_vien'
        // SỬA LỖI: Đổi tên cột SELECT sang snake_case (ma_nhan_vien, ten_nhan_vien, ...)
        String sql = "SELECT ma_nhan_vien, ten_nhan_vien, gioi_tinh, ngay_sinh, dia_chi, so_dien_thoai, ten_dang_nhap, mat_khau, chuc_vu, trang_thai_tai_khoan FROM nhan_vien WHERE ten_dang_nhap = ? AND mat_khau = ? AND trang_thai_tai_khoan = 1";
        
        NhanVien_Vanh nv = null;
        
        try (Connection conn = DBConnection.getConnection(); 
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, username);
            ps.setString(2, password);
            
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    
                    // Lấy dữ liệu từ ResultSet (SỬ DỤNG TÊN CỘT ĐÚNG: snake_case)
                    String maNhanVien = rs.getString("ma_nhan_vien");
                    String tenNhanVien = rs.getString("ten_nhan_vien");
                    String gioiTinh = rs.getString("gioi_tinh");
                    
                    // XỬ LÝ NGÀY THÁNG
                    java.sql.Date sqlNgaySinh = rs.getDate("ngay_sinh"); 
                    Date ngaySinh = null;
                    if (sqlNgaySinh != null) {
                        ngaySinh = new Date(sqlNgaySinh.getTime()); 
                    }
                    
                    String diaChi = rs.getString("dia_chi");
                    String soDienThoai = rs.getString("so_dien_thoai");
                    String tenDangNhap = rs.getString("ten_dang_nhap");
                    String matKhau = rs.getString("mat_khau");
                    String chucVu = rs.getString("chuc_vu");
                    Boolean trangThaiTaiKhoan = rs.getBoolean("trang_thai_tai_khoan"); 

                    // KHỞI TẠO ĐỐI TƯỢNG NhanVien_Vanh
                    nv = new NhanVien_Vanh(
                            maNhanVien,
                            tenNhanVien,
                            gioiTinh,
                            ngaySinh, 
                            diaChi,
                            soDienThoai,
                            tenDangNhap,
                            matKhau,
                            chucVu,
                            trangThaiTaiKhoan
                    );
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            System.err.println("Lỗi truy vấn đăng nhập: " + e.getMessage());
        } catch (Exception e) {
             e.printStackTrace();
            System.err.println("Lỗi kết nối/DAO chung: " + e.getMessage());
        }
        
        return nv; 
    }
}