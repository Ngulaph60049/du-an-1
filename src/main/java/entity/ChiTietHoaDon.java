package entity;

import java.math.BigDecimal;

public class ChiTietHoaDon {
    private String maChiTietHoaDon; // Khóa chính mới
    private String maHoaDon; 
    private String maSanPhamChiTiet; 
    private int soLuong;
    private BigDecimal donGiaBan; // Khớp với cột don_gia_ban
    private BigDecimal donGiaSauGiamSanPham; // Khớp với cột don_gia_sau_giam_san_pham
    private BigDecimal tienGiamGiaSanPham; // Khớp với cột tien_giam_gia_san_pham
    
    public ChiTietHoaDon() {}

    // Getters và Setters
    public String getMaChiTietHoaDon() { return maChiTietHoaDon; }
    public void setMaChiTietHoaDon(String maChiTietHoaDon) { this.maChiTietHoaDon = maChiTietHoaDon; }
    
    public String getMaHoaDon() { return maHoaDon; }
    public void setMaHoaDon(String maHoaDon) { this.maHoaDon = maHoaDon; }

    public String getMaSanPhamChiTiet() { return maSanPhamChiTiet; }
    public void setMaSanPhamChiTiet(String maSanPhamChiTiet) { this.maSanPhamChiTiet = maSanPhamChiTiet; }

    public int getSoLuong() { return soLuong; }
    public void setSoLuong(int soLuong) { this.soLuong = soLuong; }

    public BigDecimal getDonGiaBan() { return donGiaBan; }
    public void setDonGiaBan(BigDecimal donGiaBan) { this.donGiaBan = donGiaBan; }

    public BigDecimal getDonGiaSauGiamSanPham() { return donGiaSauGiamSanPham; }
    public void setDonGiaSauGiamSanPham(BigDecimal donGiaSauGiamSanPham) { this.donGiaSauGiamSanPham = donGiaSauGiamSanPham; }

    public BigDecimal getTienGiamGiaSanPham() { return tienGiamGiaSanPham; }
    public void setTienGiamGiaSanPham(BigDecimal tienGiamGiaSanPham) { this.tienGiamGiaSanPham = tienGiamGiaSanPham; }
    
    // Phương thức tính Thành tiền (không lưu trong DB, nhưng cần cho logic)
    public BigDecimal calculateThanhTien() {
        // Tính bằng Số lượng * Đơn giá sau giảm (nếu có)
        BigDecimal effectivePrice = (donGiaSauGiamSanPham != null) ? donGiaSauGiamSanPham : donGiaBan;
        if (effectivePrice == null) return BigDecimal.ZERO;
        
        return effectivePrice.multiply(new BigDecimal(soLuong));
    }
}