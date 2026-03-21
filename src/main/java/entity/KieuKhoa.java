/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

/**
 *
 * @author ADMIN
 */
public class KieuKhoa {
    private String maKieuKhoa;
    private String tenKieuKhoa;

    public KieuKhoa() {
    }

    public KieuKhoa(String maKieuKhoa, String tenKieuKhoa) {
        this.maKieuKhoa = maKieuKhoa;
        this.tenKieuKhoa = tenKieuKhoa;
    }

    public String getMaKieuKhoa() {
        return maKieuKhoa;
    }

    public void setMaKieuKhoa(String maKieuKhoa) {
        this.maKieuKhoa = maKieuKhoa;
    }

    public String getTenKieuKhoa() {
        return tenKieuKhoa;
    }

    public void setTenKieuKhoa(String tenKieuKhoa) {
        this.tenKieuKhoa = tenKieuKhoa;
    }

    @Override
    public String toString() {
        return "KieuKhoa{" + "maKieuKhoa=" + maKieuKhoa + ", tenKieuKhoa=" + tenKieuKhoa + '}';
    }
    
    
}
