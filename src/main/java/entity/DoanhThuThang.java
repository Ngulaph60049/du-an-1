/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

/**
 *
 * @author Admin
 */

public class DoanhThuThang {
    private int thang;
    private double doanhThu;

    public DoanhThuThang(int thang, double doanhThu) {
        this.thang = thang;
        this.doanhThu = doanhThu;
    }

    public int getThang() { return thang; }
    public void setThang(int thang) { this.thang = thang; }

    public double getDoanhThu() { return doanhThu; }
    public void setDoanhThu(double doanhThu) { this.doanhThu = doanhThu; }
}

