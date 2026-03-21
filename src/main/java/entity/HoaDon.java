package entity;

import java.math.BigDecimal;
import java.sql.Date; // Sử dụng java.sql.Date cho ngày tháng

public class HoaDon {
    private String maHoaDon;
    private String maKhachHang; 
    private String maNhanVien; 
    private Date ngayLap; 
    private BigDecimal tongThanhToan; 
    private BigDecimal giamGiaHoaDon; 
    private BigDecimal tienKhachTra; 
     private BigDecimal tienThua; 
    private String hinhThucThanhToan;
    private String trangThaiThanhToan; 

    public HoaDon() {
        this.tongThanhToan = BigDecimal.ZERO;
        this.giamGiaHoaDon = BigDecimal.ZERO;
        this.tienKhachTra = BigDecimal.ZERO;
         this.tienThua = BigDecimal.ZERO;
        this.trangThaiThanhToan = "Hóa đơn chờ"; 
        this.ngayLap = new Date(System.currentTimeMillis()); 
    }
    
    // --- Getters và Setters Đầy đủ ---
    
    public String getMaHoaDon() { return maHoaDon; }
    public void setMaHoaDon(String maHoaDon) { this.maHoaDon = maHoaDon; }

    public String getMaKhachHang() { return maKhachHang; }
    public void setMaKhachHang(String maKhachHang) { this.maKhachHang = maKhachHang; }

    public String getMaNhanVien() { return maNhanVien; }
    public void setMaNhanVien(String maNhanVien) { this.maNhanVien = maNhanVien; }

    public Date getNgayLap() { return ngayLap; }
    public void setNgayLap(Date ngayLap) { this.ngayLap = ngayLap; }

    public BigDecimal getTongThanhToan() { return tongThanhToan; }
    public void setTongThanhToan(BigDecimal tongThanhToan) { this.tongThanhToan = tongThanhToan; }

    public BigDecimal getGiamGiaHoaDon() { return giamGiaHoaDon; }
    public void setGiamGiaHoaDon(BigDecimal giamGiaHoaDon) { this.giamGiaHoaDon = giamGiaHoaDon; }

    public BigDecimal getTienKhachTra() { return tienKhachTra; }
    public void setTienKhachTra(BigDecimal tienKhachTra) { this.tienKhachTra = tienKhachTra; }

    public BigDecimal getTienThua() {
        return tienThua;
    }

    public void setTienThua(BigDecimal tienThua) {
        this.tienThua = tienThua;
    }
    
    

    public String getHinhThucThanhToan() { return hinhThucThanhToan; }
    public void setHinhThucThanhToan(String hinhThucThanhToan) { this.hinhThucThanhToan = hinhThucThanhToan; }

    public String getTrangThaiThanhToan() { return trangThaiThanhToan; }
    public void setTrangThaiThanhToan(String trangThaiThanhToan) { this.trangThaiThanhToan = trangThaiThanhToan; }

    // --- Phương thức Alias để FIX LỖI loadPendingInvoices ---
    
    /** Alias cho getTrangThaiThanhToan() */
    public String getTrangThai() { 
        return trangThaiThanhToan; 
    }
}