package entity;

import java.math.BigDecimal;

public class SanPhamChiTietView {

    // Thuộc tính từ San_pham_chi_tiet
    private String maSanPhamChiTiet;
    private String maSanPham;
    private int soLuongTon;
    private String maVach; // Đã thêm
    
    // Thuộc tính lấy từ San_pham
    private String tenSanPham;
    private BigDecimal giaBanLe;
    private String hinhAnh; // Ảnh sản phẩm

    // Thuộc tính lấy từ Thuong_hieu, Kich_co, Mau_sac, Chat_lieu
    private String tenThuongHieu;
    private String tenKichCo;
    private String tenMau;
    private String tenChatLieu; // Đã thêm
    
    // -----------------------------------------------------
    // 1. CONSTRUCTOR RỖNG (Default Constructor)
    // -----------------------------------------------------
    public SanPhamChiTietView() {
    }

    // -----------------------------------------------------
    // 2. CONSTRUCTOR ĐẦY ĐỦ THAM SỐ (Full Constructor)
    // -----------------------------------------------------
    public SanPhamChiTietView(String maSanPhamChiTiet, String maSanPham, int soLuongTon, String maVach, String tenSanPham, BigDecimal giaBanLe, String hinhAnh, String tenThuongHieu, String tenKichCo, String tenMau, String tenChatLieu) {
        this.maSanPhamChiTiet = maSanPhamChiTiet;
        this.maSanPham = maSanPham;
        this.soLuongTon = soLuongTon;
        this.maVach = maVach;
        this.tenSanPham = tenSanPham;
        this.giaBanLe = giaBanLe;
        this.hinhAnh = hinhAnh;
        this.tenThuongHieu = tenThuongHieu;
        this.tenKichCo = tenKichCo;
        this.tenMau = tenMau;
        this.tenChatLieu = tenChatLieu;
    }

    // -----------------------------------------------------
    // 3. GETTERS VÀ SETTERS ĐẦY ĐỦ
    // -----------------------------------------------------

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

    public int getSoLuongTon() {
        return soLuongTon;
    }

    public void setSoLuongTon(int soLuongTon) {
        this.soLuongTon = soLuongTon;
    }
    
    // Getter/Setter cho MaVach
    public String getMaVach() {
        return maVach;
    }

    public void setMaVach(String maVach) {
        this.maVach = maVach;
    }

    public String getTenSanPham() {
        return tenSanPham;
    }

    public void setTenSanPham(String tenSanPham) {
        this.tenSanPham = tenSanPham;
    }

    public BigDecimal getGiaBanLe() {
        return giaBanLe;
    }

    public void setGiaBanLe(BigDecimal giaBanLe) {
        this.giaBanLe = giaBanLe;
    }

    public String getHinhAnh() {
        return hinhAnh;
    }

    public void setHinhAnh(String hinhAnh) {
        this.hinhAnh = hinhAnh;
    }

    public String getTenThuongHieu() {
        return tenThuongHieu;
    }

    public void setTenThuongHieu(String tenThuongHieu) {
        this.tenThuongHieu = tenThuongHieu;
    }

    public String getTenKichCo() {
        return tenKichCo;
    }

    public void setTenKichCo(String tenKichCo) {
        this.tenKichCo = tenKichCo;
    }

    public String getTenMau() {
        return tenMau;
    }

    public void setTenMau(String tenMau) {
        this.tenMau = tenMau;
    }

    // Getter/Setter cho TenChatLieu
    public String getTenChatLieu() {
        return tenChatLieu;
    }

    public void setTenChatLieu(String tenChatLieu) {
        this.tenChatLieu = tenChatLieu;
    }
    
    // (Tùy chọn) Thêm phương thức toString để dễ dàng debug
    @Override
    public String toString() {
        return "SanPhamChiTietView{" +
                "maCT='" + maSanPhamChiTiet + '\'' +
                ", tenSP='" + tenSanPham + '\'' +
                ", gia=" + giaBanLe +
                ", ton=" + soLuongTon +
                ", kichCo='" + tenKichCo + '\'' +
                ", mau='" + tenMau + '\'' +
                '}';
    }
}