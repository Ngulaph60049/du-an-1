package entity;

public class ThuongHieu {
    private String maThuongHieu;
    private String tenThuongHieu;

    public ThuongHieu() {}

    public ThuongHieu(String maThuongHieu, String tenThuongHieu) {
        this.maThuongHieu = maThuongHieu;
        this.tenThuongHieu = tenThuongHieu;
    }

    // Getter & Setter
    public String getMaThuongHieu() { return maThuongHieu; }
    public void setMaThuongHieu(String maThuongHieu) { this.maThuongHieu = maThuongHieu; }

    public String getTenThuongHieu() { return tenThuongHieu; }
    public void setTenThuongHieu(String tenThuongHieu) { this.tenThuongHieu = tenThuongHieu; }

    @Override
    public String toString() {
        return tenThuongHieu;
    }
}
