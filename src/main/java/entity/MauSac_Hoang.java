/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

/**
 *
 * @author ADMIN
 */
public class MauSac_Hoang {
    // Tên biến khớp với cột ma_mau trong DB (chuẩn)
    private String maMau;
    private String tenMau;

    public MauSac_Hoang() {
    }

    public MauSac_Hoang(String maMau, String tenMau) {
        this.maMau = maMau;
        this.tenMau = tenMau;
    }

    // --- SỬA TÊN GETTER/SETTER CHO KHỚP BIẾN ---

    public String getMaMau() { // Đổi từ getMaMauSac thành getMaMau
        return maMau;
    }

    public void setMaMau(String maMau) { // Đổi từ setMaMauSac thành setMaMau
        this.maMau = maMau;
    }

    public String getTenMau() { // Đổi từ getTenMauSac thành getTenMau
        return tenMau;
    }

    public void setTenMau(String tenMau) { // Đổi từ setTenMauSac thành setTenMau
        this.tenMau = tenMau;
    }

    @Override
    public String toString() {
        return tenMau; 
    }
}