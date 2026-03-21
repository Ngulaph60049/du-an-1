/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

/**
 *
 * @author LE ANH NGU
 */
import java.math.BigDecimal;
import java.util.Date;
import lombok.Data;

@Data
public class HoaDonViewModel_ngu {
    // --- 1. Các thông tin cơ bản (Cũ) ---
    private String maHD;
    private String tenNhanVien;
    private String tenKhachHang;
    private String trangThai;
    private Date ngayTao;
    
    // --- 2. CÁC TRƯỜNG MỚI CẦN THÊM (Để hiển thị lên Form bên phải) ---
    private String maNV;          // Mã nhân viên (txtMaNhanVien)
    private String sdt;           // Số điện thoại (txtSDT)
    private String diaChi;        // Địa chỉ (txtDiaChi)
    
    // Dùng BigDecimal cho tiền để tính toán chính xác
    private BigDecimal tongTien;      // Tổng tiền hàng (txtTongTien)
    private BigDecimal giamGia;       // Giảm giá (txtGiamGia)
    private BigDecimal tienKhachDua;  // Tiền khách đưa (txtTienKhachDua)
    private BigDecimal tienThua;      // Tiền thừa (txtTienThua)

    // --- 3. Logic xử lý riêng ---
    
    // Nếu khách hàng null (khách lẻ), hiển thị là "Khách lẻ"
    // Lombok sẽ không ghi đè hàm này nếu bạn viết thủ công, nên yên tâm giữ lại
    public String getTenKhachHang() {
        return tenKhachHang == null ? "Khách lẻ" : tenKhachHang;
    }

    public HoaDonViewModel_ngu() {
    }
    
    // Dán cái này vào trong class HoaDonViewModel_ngu
public HoaDonViewModel_ngu(String maHD, String tenNhanVien, String tenKhachHang, String trangThai, Date ngayTao) {
    this.maHD = maHD;
    this.tenNhanVien = tenNhanVien;
    this.tenKhachHang = tenKhachHang;
    this.trangThai = trangThai;
    this.ngayTao = ngayTao;
}

    public HoaDonViewModel_ngu(String maHD, String tenNhanVien, String tenKhachHang, String trangThai, Date ngayTao, String maNV, String sdt, String diaChi, BigDecimal tongTien, BigDecimal giamGia, BigDecimal tienKhachDua, BigDecimal tienThua) {
        this.maHD = maHD;
        this.tenNhanVien = tenNhanVien;
        this.tenKhachHang = tenKhachHang;
        this.trangThai = trangThai;
        this.ngayTao = ngayTao;
        this.maNV = maNV;
        this.sdt = sdt;
        this.diaChi = diaChi;
        this.tongTien = tongTien;
        this.giamGia = giamGia;
        this.tienKhachDua = tienKhachDua;
        this.tienThua = tienThua;
    }

    public String getMaHD() {
        return maHD;
    }

    public void setMaHD(String maHD) {
        this.maHD = maHD;
    }

    public String getTenNhanVien() {
        return tenNhanVien;
    }

    public void setTenNhanVien(String tenNhanVien) {
        this.tenNhanVien = tenNhanVien;
    }

    public String getTrangThai() {
        return trangThai;
    }

    public void setTrangThai(String trangThai) {
        this.trangThai = trangThai;
    }

    public Date getNgayTao() {
        return ngayTao;
    }

    public void setNgayTao(Date ngayTao) {
        this.ngayTao = ngayTao;
    }

    public String getMaNV() {
        return maNV;
    }

    public void setMaNV(String maNV) {
        this.maNV = maNV;
    }

    public String getSdt() {
        return sdt;
    }

    public void setSdt(String sdt) {
        this.sdt = sdt;
    }

    public String getDiaChi() {
        return diaChi;
    }

    public void setDiaChi(String diaChi) {
        this.diaChi = diaChi;
    }

    public BigDecimal getTongTien() {
        return tongTien;
    }

    public void setTongTien(BigDecimal tongTien) {
        this.tongTien = tongTien;
    }

    public BigDecimal getGiamGia() {
        return giamGia;
    }

    public void setGiamGia(BigDecimal giamGia) {
        this.giamGia = giamGia;
    }

    public BigDecimal getTienKhachDua() {
        return tienKhachDua;
    }

    public void setTienKhachDua(BigDecimal tienKhachDua) {
        this.tienKhachDua = tienKhachDua;
    }

    public BigDecimal getTienThua() {
        return tienThua;
    }

    public void setTienThua(BigDecimal tienThua) {
        this.tienThua = tienThua;
    }
    
    
}
