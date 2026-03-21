/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

/**
 *
 * @author ADMIN
 */
public class CongDung {
    private String maCongDung;
    private String tenCongDung;

    public CongDung() {
    }

    public CongDung(String maCongDung, String tenCongDung) {
        this.maCongDung = maCongDung;
        this.tenCongDung = tenCongDung;
    }

    public String getMaCongDung() {
        return maCongDung;
    }

    public void setMaCongDung(String maCongDung) {
        this.maCongDung = maCongDung;
    }

    public String getTenCongDung() {
        return tenCongDung;
    }

    public void setTenCongDung(String tenCongDung) {
        this.tenCongDung = tenCongDung;
    }

    @Override
    public String toString() {
        return "CongDung{" + "maCongDung=" + maCongDung + ", tenCongDung=" + tenCongDung + '}';
    }
    
    
}
