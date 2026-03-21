/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

/**
 *
 * @author LE ANH NGU
 */
public class SanPhamViewModel_ngu {
    private String maSPCT;
    private String tenSanPham;
    private String mauSac;
    private String kichCo;
    private double giaBan;
    private int soLuongTon;

    public SanPhamViewModel_ngu() {
    }

    public SanPhamViewModel_ngu(String maSPCT, String tenSanPham, String mauSac, String kichCo, double giaBan, int soLuongTon) {
        this.maSPCT = maSPCT;
        this.tenSanPham = tenSanPham;
        this.mauSac = mauSac;
        this.kichCo = kichCo;
        this.giaBan = giaBan;
        this.soLuongTon = soLuongTon;
    }
    
    // Các hàm Getter để lấy dữ liệu ra
    public String getMaSPCT() { return maSPCT; }
    public String getTenSanPham() { return tenSanPham; }
    public String getMauSac() { return mauSac; }
    public String getKichCo() { return kichCo; }
    public double getGiaBan() { return giaBan; }
    public int getSoLuongTon() { return soLuongTon; }

    // Hàm tiện ích để đổ dữ liệu vào bảng (JTable)
    public Object[] toRowData() {
        return new Object[]{
            maSPCT, tenSanPham, mauSac, kichCo, 
            String.format("%,.0f", giaBan), // Định dạng tiền
            soLuongTon
        };
    }
}
