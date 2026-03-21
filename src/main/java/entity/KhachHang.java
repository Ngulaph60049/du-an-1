package entity;

import java.util.Date; 

public class KhachHang {
    // 1. Thuộc tính định danh
    private String maKhachHang; 
    private String tenKhachHang;
    private String soDienThoai;
    
    // 2. Thuộc tính giao dịch
    private Integer diemTichLuy; 
    
    // 3. Thuộc tính cá nhân bổ sung
    private String gioiTinh;
    private Date ngaySinh;
    private String diaChi; 
    private String email; // 🔥 THÊM THUỘC TÍNH EMAIL
    
    // -----------------------------------------------------
    // CONSTRUCTORS (Cần cập nhật các constructor đầy đủ)
    // -----------------------------------------------------

    
    public KhachHang() {
        this.diemTichLuy = 0;
    }

    // Constructor cơ bản (Tên, SĐT)
    public KhachHang(String tenKhachHang, String soDienThoai) {
        this();
        this.tenKhachHang = tenKhachHang;
        this.soDienThoai = soDienThoai;
    }
    
    // Constructor 4 tham số cơ bản
    public KhachHang(String maKhachHang, String tenKhachHang, String soDienThoai, Integer diemTichLuy) {
        this(tenKhachHang, soDienThoai); 
        this.maKhachHang = maKhachHang;
        this.diemTichLuy = diemTichLuy;
    }

    // Constructor đầy đủ (Bao gồm Email)
    public KhachHang(String maKhachHang, String tenKhachHang, String soDienThoai, Integer diemTichLuy, String gioiTinh, Date ngaySinh, String diaChi, String email) {
        this(maKhachHang, tenKhachHang, soDienThoai, diemTichLuy);
        this.gioiTinh = gioiTinh;
        this.ngaySinh = ngaySinh;
        this.diaChi = diaChi;
        this.email = email; // 🔥 CẬP NHẬT CONSTRUCTOR
    }
    
    // -----------------------------------------------------
    // GETTERS VÀ SETTERS ĐẦY ĐỦ
    // -----------------------------------------------------

    public String getMaKhachHang() { return maKhachHang; }
    public void setMaKhachHang(String maKhachHang) { this.maKhachHang = maKhachHang; }
    
    public String getTenKhachHang() { return tenKhachHang; }
    public void setTenKhachHang(String tenKhachHang) { this.tenKhachHang = tenKhachHang; }
    
    public String getSoDienThoai() { return soDienThoai; }
    public void setSoDienThoai(String soDienThoai) { this.soDienThoai = soDienThoai; }
    
    public Integer getDiemTichLuy() { return diemTichLuy; }
    public void setDiemTichLuy(Integer diemTichLuy) { this.diemTichLuy = diemTichLuy; }

    public String getGioiTinh() { return gioiTinh; }
    public void setGioiTinh(String gioiTinh) { this.gioiTinh = gioiTinh; }

    public Date getNgaySinh() { return ngaySinh; }
    public void setNgaySinh(Date ngaySinh) { this.ngaySinh = ngaySinh; }

    public String getDiaChi() { return diaChi; }
    public void setDiaChi(String diaChi) { this.diaChi = diaChi; }
    
    // 🔥 GETTER VÀ SETTER CHO EMAIL
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}