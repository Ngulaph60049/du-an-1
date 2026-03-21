/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

import java.sql.Date;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@NoArgsConstructor
@Getter
@Setter
@AllArgsConstructor
@ToString
@Data
/**
 *
 * @author LE ANH NGU
 */
public class KhuyenMai {
     private String ma_khuyen_mai;
    private String ten_khuyen_mai;
    private Date ngay_bat_dau;
    private Date ngay_ket_thuc;
    private String ten_san_pham;
    private double muc_giam_gia;
    private String trang_thai;

    
}
