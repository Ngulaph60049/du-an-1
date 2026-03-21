package entity;

public class SanPhamChiTiet {

    private String maSanPhamChiTiet;
    private String maSanPham;
    private String maKichCo;
    private String maMau;
    private String maKieuDang;
    private String maKieuKhoa;
    private String maCongDung;
    private int soLuongTon;
    private String maVach;

    public SanPhamChiTiet() {
    }

    public SanPhamChiTiet(String maSanPhamChiTiet, String maSanPham, String maKichCo, String maMau,
                          String maKieuDang, String maKieuKhoa, String maCongDung,
                          int soLuongTon, String maVach) {
        this.maSanPhamChiTiet = maSanPhamChiTiet;
        this.maSanPham = maSanPham;
        this.maKichCo = maKichCo;
        this.maMau = maMau;
        this.maKieuDang = maKieuDang;
        this.maKieuKhoa = maKieuKhoa;
        this.maCongDung = maCongDung;
        this.soLuongTon = soLuongTon;
        this.maVach = maVach;
    }

    public String getMaSanPhamChiTiet() {
        return maSanPhamChiTiet;
    }

    public void setMaSanPhamChiTiet(String maSanPhamChiTiet) {
        this.maSanPhamChiTiet = maSanPhamChiTiet;
    }

    public String getMaSanPham() {
        return maSanPham;
    }

    public void setMaSanPham(String maSanPham) {
        this.maSanPham = maSanPham;
    }

    public String getMaKichCo() {
        return maKichCo;
    }

    public void setMaKichCo(String maKichCo) {
        this.maKichCo = maKichCo;
    }

    public String getMaMau() {
        return maMau;
    }

    public void setMaMau(String maMau) {
        this.maMau = maMau;
    }

    public String getMaKieuDang() {
        return maKieuDang;
    }

    public void setMaKieuDang(String maKieuDang) {
        this.maKieuDang = maKieuDang;
    }

    public String getMaKieuKhoa() {
        return maKieuKhoa;
    }

    public void setMaKieuKhoa(String maKieuKhoa) {
        this.maKieuKhoa = maKieuKhoa;
    }

    public String getMaCongDung() {
        return maCongDung;
    }

    public void setMaCongDung(String maCongDung) {
        this.maCongDung = maCongDung;
    }

    public int getSoLuongTon() {
        return soLuongTon;
    }

    public void setSoLuongTon(int soLuongTon) {
        this.soLuongTon = soLuongTon;
    }

    public String getMaVach() {
        return maVach;
    }

    public void setMaVach(String maVach) {
        this.maVach = maVach;
    }

    @Override
    public String toString() {
        return maSanPhamChiTiet + " - " + maSanPham;
    }
}
