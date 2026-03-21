
package entity;

public class KieuDang_Hoang {
    private String maKieuDang;
    private String tenKieuDang;

    public KieuDang_Hoang() {
    }

    public KieuDang_Hoang(String maKieuDang, String tenKieuDang) {
        this.maKieuDang = maKieuDang;
        this.tenKieuDang = tenKieuDang;
    }

    public String getMaKieuDang() {
        return maKieuDang;
    }

    public void setMaKieuDang(String maKieuDang) {
        this.maKieuDang = maKieuDang;
    }

    public String getTenKieuDang() {
        return tenKieuDang;
    }

    public void setTenKieuDang(String tenKieuDang) {
        this.tenKieuDang = tenKieuDang;
    }

    @Override
    public String toString() {
        return  tenKieuDang;
    }
    
    
}
