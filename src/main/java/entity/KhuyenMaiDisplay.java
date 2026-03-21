package entity;

import java.sql.Date;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class KhuyenMaiDisplay {
    
    private String maKhuyenMai;
    private String tenKhuyenMai;
    private Date ngayBatDau;
    private Date ngayKetThuc;
    private String tenSanPhamApDung; // Dữ liệu JOIN từ bảng san_pham
    private Double mucGiamGia;        // Dữ liệu JOIN từ gia_tri_giam
    private String trangThaiHienThi; // Dữ liệu TÍNH TOÁN (Còn hạn/Hết hạn)
    
    // Lưu ý: Cần thêm getter/setter thủ công nếu không sử dụng Lombok
}