package entity;

/**
 * Entity đại diện cho bảng mau_sac (Màu sắc).
 */
public class MauSac {
    
    private String maMau;
    private String tenMau;

    // Constructors
    public MauSac() {
    }

    public MauSac(String maMau, String tenMau) {
        this.maMau = maMau;
        this.tenMau = tenMau;
    }

    // Getters và Setters
    public String getMaMau() {
        return maMau;
    }

    public void setMaMau(String maMau) {
        this.maMau = maMau;
    }

    public String getTenMau() {
        return tenMau;
    }

    public void setTenMau(String tenMau) {
        this.tenMau = tenMau;
    }

    // Phương thức toString (thường dùng để hiển thị trong ComboBox/List)
    @Override
    public String toString() {
        return tenMau;
    }
}