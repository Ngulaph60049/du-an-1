/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

import java.math.BigDecimal;
import java.sql.Date;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
/**
 *
 * @author LE ANH NGU
 */
public class HoaDon_ngu {
    private String ma_hoa_don;
    private String ma_khach_hang;
    private String ma_nhan_vien;
    private Date ngay_lap;                 // Đổi từ ngay_tao -> ngay_lap
    private BigDecimal tong_thanh_toan;    // Mới
    private BigDecimal giam_gia_hoa_don;   // Mới
    private BigDecimal tien_khach_tra;     // Mới
    private String hinh_thuc_thanh_toan;   // Mới
    private String trang_thai_thanh_toan;
}
