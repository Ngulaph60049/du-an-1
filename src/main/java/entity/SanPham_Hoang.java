package entity;
import java.math.BigDecimal;

public class SanPham_Hoang {
    private String maSanPham;
    private String maThuongHieu;
    private String maChatLieu;
    private String tenSanPham;
    private BigDecimal giaBanLe; 
    private String hinhAnh;

    public SanPham_Hoang() { }

    // Getter & Setter (Bắt buộc phải có để XQuery dùng Reflection)
    public String getMaSanPham() { return maSanPham; }
    public void setMaSanPham(String maSanPham) { this.maSanPham = maSanPham; }

    public String getMaThuongHieu() { return maThuongHieu; }
    public void setMaThuongHieu(String maThuongHieu) { this.maThuongHieu = maThuongHieu; }

    public String getMaChatLieu() { return maChatLieu; }
    public void setMaChatLieu(String maChatLieu) { this.maChatLieu = maChatLieu; }

    public String getTenSanPham() { return tenSanPham; }
    public void setTenSanPham(String tenSanPham) { this.tenSanPham = tenSanPham; }

    public BigDecimal getGiaBanLe() { return giaBanLe; }
    public void setGiaBanLe(BigDecimal giaBanLe) { this.giaBanLe = giaBanLe; }

    public String getHinhAnh() { return hinhAnh; }
    public void setHinhAnh(String hinhAnh) { this.hinhAnh = hinhAnh; }
}