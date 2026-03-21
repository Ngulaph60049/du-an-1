package entity;

import java.sql.Date;



public class NhanVien {
    private String maNhanVien;
    private String tenNhanVien;
    private String gioiTinh;
    private Date ngaySinh;
    private String diaChi;
    private String soDienThoai;
    private String tenDangNhap;
    private String matKhau;
    private Boolean trangThaiTaiKhoan; // DEFAULT 1

    // Default Constructor
    public NhanVien() {
    }

    // Full Constructor
    public NhanVien(String maNhanVien, String tenNhanVien, String gioiTinh, Date ngaySinh, String diaChi, String soDienThoai, String tenDangNhap, String matKhau, Boolean trangThaiTaiKhoan) {
        this.maNhanVien = maNhanVien;
        this.tenNhanVien = tenNhanVien;
        this.gioiTinh = gioiTinh;
        this.ngaySinh = ngaySinh;
        this.diaChi = diaChi;
        this.soDienThoai = soDienThoai;
        this.tenDangNhap = tenDangNhap;
        this.matKhau = matKhau;
        this.trangThaiTaiKhoan = trangThaiTaiKhoan;
    }

    // Getters
    public String getMaNhanVien() { return maNhanVien; }
    public String getTenNhanVien() { return tenNhanVien; }
    public String getGioiTinh() { return gioiTinh; }
    public Date getNgaySinh() { return ngaySinh; }
    public String getDiaChi() { return diaChi; }
    public String getSoDienThoai() { return soDienThoai; }
    public String getTenDangNhap() { return tenDangNhap; }
    public String getMatKhau() { return matKhau; }
    public Boolean getTrangThaiTaiKhoan() { return trangThaiTaiKhoan; }

    // Setters
    public void setMaNhanVien(String maNhanVien) { this.maNhanVien = maNhanVien; }
    public void setTenNhanVien(String tenNhanVien) { this.tenNhanVien = tenNhanVien; }
    public void setGioiTinh(String gioiTinh) { this.gioiTinh = gioiTinh; }
    public void setNgaySinh(Date ngaySinh) { this.ngaySinh = ngaySinh; }
    public void setDiaChi(String diaChi) { this.diaChi = diaChi; }
    public void setSoDienThoai(String soDienThoai) { this.soDienThoai = soDienThoai; }
    public void setTenDangNhap(String tenDangNhap) { this.tenDangNhap = tenDangNhap; }
    public void setMatKhau(String matKhau) { this.matKhau = matKhau; }
    public void setTrangThaiTaiKhoan(Boolean trangThaiTaiKhoan) { this.trangThaiTaiKhoan = trangThaiTaiKhoan; }
}

