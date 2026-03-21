/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

import java.math.BigDecimal;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data // Tự động tạo Getter, Setter, toString, equals, hashCode
@NoArgsConstructor // Tự động tạo constructor không tham số
@AllArgsConstructor
public class ChiTietHoaDon_ngu {
    private String maChiTietHoaDon;
    private String maHoaDon;
    private String maSanPhamChiTiet;
    private int soLuong;
    private BigDecimal donGiaBan; // Giá bán gốc (don_gia_ban)
    private BigDecimal tienGiamGiaSanPham; // Tiền giảm giá (tien_giam_gia_san_pham)
    private BigDecimal donGiaSauGiamSanPham; // Đơn giá sau giảm (don_gia_sau_giam_san_pham)
    
    // --- Thuộc tính bổ sung để hiển thị trên bảng chi tiết hóa đơn (JOIN từ các bảng khác) ---
    private String tenSanPham; // Tên sản phẩm (ten_san_pham - JOIN san_pham)
    private BigDecimal thanhTien; // Thành tiền (soLuong * donGiaSauGiam)
    private String trangThaiHoaDon;
    
    public ChiTietHoaDon_ngu(
        String maSanPhamChiTiet, 
        String tenSanPham, 
        int soLuong, 
        BigDecimal donGiaBan, 
        BigDecimal tienGiamGiaSanPham, 
        BigDecimal thanhTien, 
        String trangThaiHoaDon
    ) {
        this.maSanPhamChiTiet = maSanPhamChiTiet;
        this.tenSanPham = tenSanPham;
        this.soLuong = soLuong;
        this.donGiaBan = donGiaBan;
        this.tienGiamGiaSanPham = tienGiamGiaSanPham;
        this.thanhTien = thanhTien;
        this.trangThaiHoaDon = trangThaiHoaDon;
        // Có thể tính donGiaSauGiamSanPham = donGiaBan - tienGiamGiaSanPham tại đây nếu cần
    }
}
