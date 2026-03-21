package entity;

import java.math.BigDecimal;
import java.util.Vector; 

/**
 * Lớp dùng để hiển thị dữ liệu Giỏ hàng trên JTable và truyền dữ liệu qua lại.
 */
public class GioHangViewModel {

    // 1. Thông tin định danh và mô tả
    private String maSanPhamChiTiet; 
    private String tenSanPham;
    private String tenKichCo;
    private String tenMau;
    private String maVach;
    
    // 2. Thông tin giao dịch/số lượng
    private int soLuongMua; 
    private BigDecimal giaBanLe; // Đơn giá gốc
    private BigDecimal tienGiamGiaSanPham; 
    private BigDecimal donGiaSauGiam; // Giá cuối cùng của 1 sản phẩm
    private BigDecimal thanhTien; // Tổng tiền = donGiaSauGiam * soLuongMua

    public GioHangViewModel() {
        this.tienGiamGiaSanPham = BigDecimal.ZERO; 
        this.donGiaSauGiam = BigDecimal.ZERO;
        this.thanhTien = BigDecimal.ZERO;
    }
    
    // Constructor đầy đủ (Ví dụ)
    public GioHangViewModel(String maSanPhamChiTiet, String tenSanPham, String tenKichCo, String tenMau, String maVach, BigDecimal giaBanLe, int soLuongMua) {
        this.maSanPhamChiTiet = maSanPhamChiTiet;
        this.tenSanPham = tenSanPham;
        this.tenKichCo = tenKichCo;
        this.tenMau = tenMau;
        this.maVach = maVach;
        this.giaBanLe = giaBanLe;
        this.soLuongMua = soLuongMua;
        this.tienGiamGiaSanPham = BigDecimal.ZERO;
        this.donGiaSauGiam = giaBanLe;
        this.updateThanhTien();
    }
    
    private BigDecimal calculateThanhTien() {
        return this.donGiaSauGiam.multiply(new BigDecimal(this.soLuongMua));
    }

    public void updateThanhTien() {
        this.thanhTien = calculateThanhTien();
    }

    // --- Getters và Setters Đầy đủ ---

    public String getMaSanPhamChiTiet() { return maSanPhamChiTiet; }
    public void setMaSanPhamChiTiet(String maSanPhamChiTiet) { this.maSanPhamChiTiet = maSanPhamChiTiet; }

    public String getTenSanPham() { return tenSanPham; }
    public void setTenSanPham(String tenSanPham) { this.tenSanPham = tenSanPham; }

    public String getTenKichCo() { return tenKichCo; }
    public void setTenKichCo(String tenKichCo) { this.tenKichCo = tenKichCo; }

    public String getTenMau() { return tenMau; }
    public void setTenMau(String tenMau) { this.tenMau = tenMau; }

    public String getMaVach() { return maVach; }
    public void setMaVach(String maVach) { this.maVach = maVach; }

    public int getSoLuongMua() { return soLuongMua; }
    public void setSoLuongMua(int soLuongMua) { 
        this.soLuongMua = soLuongMua; 
        this.updateThanhTien(); 
    }

    public BigDecimal getGiaBanLe() { return giaBanLe; }
    public void setGiaBanLe(BigDecimal giaBanLe) { this.giaBanLe = giaBanLe; }

    public BigDecimal getTienGiamGiaSanPham() { return tienGiamGiaSanPham; }
    public void setTienGiamGiaSanPham(BigDecimal tienGiamGiaSanPham) { 
        this.tienGiamGiaSanPham = tienGiamGiaSanPham; 
    }

    public BigDecimal getDonGiaSauGiam() { return donGiaSauGiam; }
    public void setDonGiaSauGiam(BigDecimal donGiaSauGiam) { 
        this.donGiaSauGiam = donGiaSauGiam; 
        this.updateThanhTien(); 
    }

    public BigDecimal getThanhTien() { return thanhTien; }
    public void setThanhTien(BigDecimal thanhTien) { this.thanhTien = thanhTien; }
    
    // -----------------------------------------------------
    // PHƯƠNG THỨC ALIAS ĐỂ FIX LỖI "CANNOT FIND SYMBOL"
    // -----------------------------------------------------
    
    /** Alias cho getTenMau() (fix lỗi fillCartTable gọi getTenMauSac) */
    public String getTenMauSac() {
        return tenMau;
    }

    /** Alias cho getGiaBanLe() (fix lỗi fillCartTable gọi getDonGiaBanLe) */
    public BigDecimal getDonGiaBanLe() {
        return giaBanLe;
    }

    /** Alias cho getMaSanPhamChiTiet() (fix lỗi completeHoaDon gọi getMaBienThe) */
    public String getMaBienThe() {
        return maSanPhamChiTiet;
    }
    
    /** Alias cho getSoLuongMua() (fix lỗi completeHoaDon gọi getSoLuong) */
    public int getSoLuong() {
        return soLuongMua;
    }
    
    public Object[] toRowData() {
        return new Object[]{
            maSanPhamChiTiet, 
            tenSanPham,       
            tenKichCo,        
            tenMau,           
            soLuongMua,       
            donGiaSauGiam, // Hiển thị giá sau giảm
            thanhTien         
        };
    }
}