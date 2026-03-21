package entity;

import java.sql.Date;

public class DoanhThuThoiGian {
    private Date ngay;
    private Integer thang;
    private Integer nam;
    private double doanhThu;

    public DoanhThuThoiGian() {
    }

    // theo ngày
    public DoanhThuThoiGian(Date ngay, double doanhThu) {
        this.ngay = ngay;
        this.doanhThu = doanhThu;
    }

    // theo tháng/năm
    public DoanhThuThoiGian(Integer thang, Integer nam, double doanhThu) {
        this.thang = thang;
        this.nam = nam;
        this.doanhThu = doanhThu;
    }

    // theo năm
    public DoanhThuThoiGian(Integer nam, double doanhThu) {
        this.nam = nam;
        this.doanhThu = doanhThu;
    }

    public Date getNgay() {
        return ngay;
    }

    public void setNgay(Date ngay) {
        this.ngay = ngay;
    }

    public Integer getThang() {
        return thang;
    }

    public void setThang(Integer thang) {
        this.thang = thang;
    }

    public Integer getNam() {
        return nam;
    }

    public void setNam(Integer nam) {
        this.nam = nam;
    }

    public double getDoanhThu() {
        return doanhThu;
    }

    public void setDoanhThu(double doanhThu) {
        this.doanhThu = doanhThu;
    }
}
