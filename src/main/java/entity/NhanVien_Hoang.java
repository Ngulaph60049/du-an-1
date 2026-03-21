package entity;

import java.time.LocalDate;
import java.util.Objects;

public class NhanVien_Hoang {
    // Theo bảng dbo.nhan_vien:
    // ma_nhan_vien (char(10), not null)
    // ten_nhan_vien (nvarchar(100), not null)
    // gioi_tinh (nvarchar(10), null)
    // ngay_sinh (date, null)
    // so_dien_thoai (varchar(20), null)
    // ten_dang_nhap (varchar(50), not null)
    // mat_khau (nvarchar(50), not null)
    // trang_thai_tai_khoan (bit, null)
    // dia_chi (nvarchar(255), null)

    private String maNhanVien;            // CHAR(10)
    private String tenNhanVien;           // NVARCHAR(100)
    private String gioiTinh;              // NVARCHAR(10)
    private LocalDate ngaySinh;           // DATE
    private String soDienThoai;           // VARCHAR(20)
    private String tenDangNhap;           // VARCHAR(50)
    private String matKhau;               // NVARCHAR(50)
    private Boolean trangThaiTaiKhoan;    // BIT (có thể null)
    private String diaChi;                // NVARCHAR(255)

    public NhanVien_Hoang() {}

    public NhanVien_Hoang(String maNhanVien, String tenNhanVien, String gioiTinh, LocalDate ngaySinh,
                    String diaChi, String soDienThoai, String tenDangNhap, String matKhau,
                    Boolean trangThaiTaiKhoan) {
        this.maNhanVien = trimToLength(maNhanVien, 10);
        this.tenNhanVien = tenNhanVien;
        this.gioiTinh = gioiTinh;
        this.ngaySinh = ngaySinh;
        this.diaChi = diaChi;
        this.soDienThoai = soDienThoai;
        this.tenDangNhap = tenDangNhap;
        this.matKhau = matKhau;
        this.trangThaiTaiKhoan = trangThaiTaiKhoan;
    }

    private static String trimToLength(String s, int max) {
        if (s == null) return null;
        s = s.trim();
        return s.length() > max ? s.substring(0, max) : s;
    }

    public String getMaNhanVien() { return maNhanVien; }
    public void setMaNhanVien(String maNhanVien) { this.maNhanVien = trimToLength(maNhanVien, 10); }

    public String getTenNhanVien() { return tenNhanVien; }
    public void setTenNhanVien(String tenNhanVien) { this.tenNhanVien = tenNhanVien; }

    public String getGioiTinh() { return gioiTinh; }
    public void setGioiTinh(String gioiTinh) { this.gioiTinh = gioiTinh; }

    public LocalDate getNgaySinh() { return ngaySinh; }
    public void setNgaySinh(LocalDate ngaySinh) { this.ngaySinh = ngaySinh; }

    public String getSoDienThoai() { return soDienThoai; }
    public void setSoDienThoai(String soDienThoai) { this.soDienThoai = soDienThoai; }

    public String getTenDangNhap() { return tenDangNhap; }
    public void setTenDangNhap(String tenDangNhap) { this.tenDangNhap = tenDangNhap; }

    public String getMatKhau() { return matKhau; }
    public void setMatKhau(String matKhau) { this.matKhau = matKhau; }

    public Boolean getTrangThaiTaiKhoan() { return trangThaiTaiKhoan; }
    public void setTrangThaiTaiKhoan(Boolean trangThaiTaiKhoan) { this.trangThaiTaiKhoan = trangThaiTaiKhoan; }

    public String getDiaChi() { return diaChi; }
    public void setDiaChi(String diaChi) { this.diaChi = diaChi; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof NhanVien_Hoang)) return false;
        NhanVien_Hoang that = (NhanVien_Hoang) o;
        return Objects.equals(maNhanVien, that.maNhanVien);
    }

    @Override
    public int hashCode() { return Objects.hash(maNhanVien); }

    @Override
    public String toString() {
        return "NhanVien{" +
                "maNhanVien='" + maNhanVien + '\'' +
                ", tenNhanVien='" + tenNhanVien + '\'' +
                ", gioiTinh='" + gioiTinh + '\'' +
                ", ngaySinh=" + ngaySinh +
                ", soDienThoai='" + soDienThoai + '\'' +
                ", tenDangNhap='" + tenDangNhap + '\'' +
                ", matKhau='********'" +
                ", trangThaiTaiKhoan=" + trangThaiTaiKhoan +
                ", diaChi='" + diaChi + '\'' +
                '}';
    }
}
