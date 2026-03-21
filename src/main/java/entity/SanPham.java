package entity;

import java.math.BigDecimal;
// import java.util.List; // Không cần thiết nếu chỉ ánh xạ thuộc tính cơ bản

// Lớp ánh xạ cho bảng 'san_pham'
import java.math.BigDecimal;

public class SanPham {
    private String maSanPham;
    private String maThuongHieu;
    private String maDonViTinh;
    private String maChatLieu;
    private String tenSanPham;
    private BigDecimal giaBanLe;
    private String hinhAnh;
    private Boolean trangThai; // 1: đang bán, 0: ngừng bán
    private Integer soLuong;

    // Default Constructor
    public SanPham() {
    }

    // Full Constructor
    public SanPham(String maSanPham, String maThuongHieu, String maDonViTinh, String maChatLieu, String tenSanPham, BigDecimal giaBanLe, String hinhAnh, Boolean trangThai, Integer soLuong) {
        this.maSanPham = maSanPham;
        this.maThuongHieu = maThuongHieu;
        this.maDonViTinh = maDonViTinh;
        this.maChatLieu = maChatLieu;
        this.tenSanPham = tenSanPham;
        this.giaBanLe = giaBanLe;
        this.hinhAnh = hinhAnh;
        this.trangThai = trangThai;
        this.soLuong = soLuong;
    }

    // Getters
    public String getMaSanPham() { return maSanPham; }
    public String getMaThuongHieu() { return maThuongHieu; }
    public String getMaDonViTinh() { return maDonViTinh; }
    public String getMaChatLieu() { return maChatLieu; }
    public String getTenSanPham() { return tenSanPham; }
    public BigDecimal getGiaBanLe() { return giaBanLe; }
    public String getHinhAnh() { return hinhAnh; }
    public Boolean getTrangThai() { return trangThai; }
    public Integer getSoLuong() { return soLuong; }

    // Setters
    public void setMaSanPham(String maSanPham) { this.maSanPham = maSanPham; }
    public void setMaThuongHieu(String maThuongHieu) { this.maThuongHieu = maThuongHieu; }
    public void setMaDonViTinh(String maDonViTinh) { this.maDonViTinh = maDonViTinh; }
    public void setMaChatLieu(String maChatLieu) { this.maChatLieu = maChatLieu; }
    public void setTenSanPham(String tenSanPham) { this.tenSanPham = tenSanPham; }
    public void setGiaBanLe(BigDecimal giaBanLe) { this.giaBanLe = giaBanLe; }
    public void setHinhAnh(String hinhAnh) { this.hinhAnh = hinhAnh; }
    public void setTrangThai(Boolean trangThai) { this.trangThai = trangThai; }
    public void setSoLuong(Integer soLuong) { this.soLuong = soLuong; }

}