/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

import java.sql.Date;

/**
 *
 * @author LE ANH NGU
 */
public class KhuyenMaiViewModel_ngu {
    private String maKM;
    private String tenKM;
    private Date ngayBD;
    private Date ngayKT;
    private String tenSP;
    private double mucGiam;
    private String loaiKM;

    public KhuyenMaiViewModel_ngu() {
    }

    public KhuyenMaiViewModel_ngu(String maKM, String tenKM, Date ngayBD, Date ngayKT, String tenSP, double mucGiam, String loaiKM) {
        this.maKM = maKM;
        this.tenKM = tenKM;
        this.ngayBD = ngayBD;
        this.ngayKT = ngayKT;
        this.tenSP = tenSP;
        this.mucGiam = mucGiam;
        this.loaiKM = loaiKM;
    }
    
    // Hàm logic: Tự động xác định trạng thái
    public String getTrangThai() {
    // Dùng java.util.Date để lấy chính xác thời gian thực tế lúc chạy code
    java.util.Date now = new java.util.Date();
    
    if (this.ngayBD != null && now.before(this.ngayBD)) {
        return "Chưa bắt đầu";
    } else if (this.ngayKT != null && now.after(this.ngayKT)) {
        return "Hết hiệu lực";
    } else {
        return "Đang diễn ra"; // Còn hiệu lực
    }
}

    // Hàm chuyển đổi dữ liệu để đổ vào JTable
    public Object[] toRowData() {
        return new Object[]{
            maKM,
            tenKM,
            ngayBD,
            ngayKT,
            tenSP,
            String.format("%,.0f", mucGiam), // Định dạng tiền/số
            getTrangThai(), // Gọi hàm tính trạng thái
            loaiKM
        };
    }
}
