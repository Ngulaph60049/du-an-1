package entity;

/**
 * Entity đại diện cho bảng kich_co (Kích cỡ).
 */
public class KichCo {
    
    private String maKichCo;
    private String tenKichCo;

    // Constructors
    public KichCo() {
    }

    public KichCo(String maKichCo, String tenKichCo) {
        this.maKichCo = maKichCo;
        this.tenKichCo = tenKichCo;
    }

    // Getters và Setters
    public String getMaKichCo() {
        return maKichCo;
    }

    public void setMaKichCo(String maKichCo) {
        this.maKichCo = maKichCo;
    }

    public String getTenKichCo() {
        return tenKichCo;
    }

    public void setTenKichCo(String tenKichCo) {
        this.tenKichCo = tenKichCo;
    }

    // Phương thức toString
    @Override
    public String toString() {
        return tenKichCo;
    }
}