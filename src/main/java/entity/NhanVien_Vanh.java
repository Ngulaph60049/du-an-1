package entity;

import java.util.Date; // Sử dụng java.util.Date để tương thích rộng hơn

public class NhanVien_Vanh {
    private String maNhanVien; // Mã Nhân Viên
    private String tenNhanVien; // Tên Nhân Viên
    private String gioiTinh; // Giới Tính
    private Date ngaySinh; // Ngày Sinh (Đã đổi sang java.util.Date)
    private String diaChi; // Địa Chỉ
    private String soDienThoai; // Số Điện Thoại
    private String tenDangNhap; // Tên Đăng Nhập
    private String matKhau; // Mật Khẩu
    private String chucVu; // Chức Vụ
    private Boolean trangThaiTaiKhoan; // Trạng Thái Tài Khoản (DEFAULT 1)

    // Default Constructor
    public NhanVien_Vanh() {
    }

    /**
     * Full Constructor cho đối tượng Nhân viên
     * Bao gồm tất cả 10 thuộc tính
     */
    public NhanVien_Vanh(String maNhanVien, String tenNhanVien, String gioiTinh, Date ngaySinh, String diaChi, String soDienThoai, String tenDangNhap, String matKhau, String chucVu, Boolean trangThaiTaiKhoan) {
        this.maNhanVien = maNhanVien;
        this.tenNhanVien = tenNhanVien;
        this.gioiTinh = gioiTinh;
        this.ngaySinh = ngaySinh;
        this.diaChi = diaChi;
        this.soDienThoai = soDienThoai;
        this.tenDangNhap = tenDangNhap;
        this.matKhau = matKhau;
        this.chucVu = chucVu;
        this.trangThaiTaiKhoan = trangThaiTaiKhoan;
    }

    // --- Getters ---
    public String getMaNhanVien() { return maNhanVien; }
    public String getTenNhanVien() { return tenNhanVien; }
    public String getGioiTinh() { return gioiTinh; }
    public Date getNgaySinh() { return ngaySinh; } // Trả về java.util.Date
    public String getDiaChi() { return diaChi; }
    public String getSoDienThoai() { return soDienThoai; }
    public String getTenDangNhap() { return tenDangNhap; }
    public String getMatKhau() { return matKhau; }
    public String getChucVu() { return chucVu; } 
    public Boolean getTrangThaiTaiKhoan() { return trangThaiTaiKhoan; }

    // --- Setters ---
    public void setMaNhanVien(String maNhanVien) { this.maNhanVien = maNhanVien; }
    public void setTenNhanVien(String tenNhanVien) { this.tenNhanVien = tenNhanVien; }
    public void setGioiTinh(String gioiTinh) { this.gioiTinh = gioiTinh; }
    public void setNgaySinh(Date ngaySinh) { this.ngaySinh = ngaySinh; } // Nhận java.util.Date
    public void setDiaChi(String diaChi) { this.diaChi = diaChi; }
    public void setSoDienThoai(String soDienThoai) { this.soDienThoai = soDienThoai; }
    public void setTenDangNhap(String tenDangNhap) { this.tenDangNhap = tenDangNhap; }
    public void setMatKhau(String matKhau) { this.matKhau = matKhau; }
    public void setChucVu(String chucVu) { this.chucVu = chucVu; }
    public void setTrangThaiTaiKhoan(Boolean trangThaiTaiKhoan) { this.trangThaiTaiKhoan = trangThaiTaiKhoan; }
    
    // --- Phương thức toString (Tùy chọn, hữu ích cho debugging) ---
    @Override
    public String toString() {
        return "NhanVien{" + "maNhanVien=" + maNhanVien + ", tenNhanVien=" + tenNhanVien + ", chucVu=" + chucVu + '}';
    }
}