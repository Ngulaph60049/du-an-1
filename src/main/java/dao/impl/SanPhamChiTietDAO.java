package dao.impl; 

import entity.SanPhamChiTietView;
import util.XQuery; // Import class tiện ích XQuery
import java.util.List;
import java.math.BigDecimal; 
import util.XJdbc;

public class SanPhamChiTietDAO {
    
    // Khai báo câu truy vấn SELECT đầy đủ
    // LƯU Ý QUAN TRỌNG: Tên cột truy vấn (AS) phải KHỚP CHÍNH XÁC với tên thuộc tính trong SanPhamChiTietView.java 
    // Nếu tên cột CSDL là 'ten_san_pham' nhưng setter là 'setTenSanPham', XQuery sẽ tự động tìm cột 'TenSanPham'.
    // Để đảm bảo hoạt động TỐT NHẤT với Reflection, chúng ta nên ALIAS (đặt tên lại) cột SQL sao cho khớp.
    
    private final String SELECT_ALL_SQL = 
        "SELECT " +
        "  ct.ma_san_pham_chi_tiet AS maSanPhamChiTiet, " + // Alias để khớp với setter setMaSanPhamChiTiet
        "  ct.ma_san_pham AS maSanPham, " + 
        "  ct.so_luong_ton AS soLuongTon, " + 
        "  ct.ma_vach AS maVach, " + 
        "  sp.ten_san_pham AS tenSanPham, " + 
        "  sp.gia_ban_le AS giaBanLe, " + 
        "  sp.hinh_anh AS hinhAnh, " + 
        "  th.ten_thuong_hieu AS tenThuongHieu, " + 
        "  kc.ten_kich_co AS tenKichCo, " + 
        "  ms.ten_mau AS tenMau, " +
        "  cl.ten_chat_lieu AS tenChatLieu " +
        "FROM san_pham_chi_tiet ct " +
        "JOIN san_pham sp ON ct.ma_san_pham = sp.ma_san_pham " +
        "JOIN thuong_hieu th ON sp.ma_thuong_hieu = th.ma_thuong_hieu " +
        "JOIN kich_co kc ON ct.ma_kich_co = kc.ma_kich_co " +
        "JOIN mau_sac ms ON ct.ma_mau = ms.ma_mau " +
        "JOIN chat_lieu cl ON sp.ma_chat_lieu = cl.ma_chat_lieu"; // Cần đảm bảo cột ma_chat_lieu có trong bảng san_pham

   
    private final String SELECT_BY_NAME_SQL =
    SELECT_ALL_SQL + " WHERE sp.ten_san_pham LIKE ?";
    
    // Trong dao.impl.SanPhamChiTietDAO.java

// ... (sau SELECT_ALL_SQL và SELECT_BY_NAME_SQL)
private final String SEARCH_MULTI_FIELD_SQL =
    SELECT_ALL_SQL + " WHERE sp.ten_san_pham LIKE ? OR ms.ten_mau LIKE ? OR th.ten_thuong_hieu LIKE ? OR ct.ma_vach LIKE ?";


    private final String UPDATE_TON_KHO_REFUND_SQL = """
    UPDATE san_pham_chi_tiet 
    SET so_luong_ton = so_luong_ton + ? 
    WHERE ma_san_pham_chi_tiet = ?
""";
    public List<SanPhamChiTietView> findAllDetailed() {
        // Sử dụng XQuery.getBeanList() để tự động thực thi truy vấn và ánh xạ
        try {
            return XQuery.getBeanList(SanPhamChiTietView.class, SELECT_ALL_SQL);
        } catch (RuntimeException e) {
            // Xử lý lỗi CSDL hoặc lỗi Reflection tại đây
            System.err.println("Lỗi khi tải danh sách sản phẩm chi tiết:");
            e.printStackTrace();
            return null; // Trả về null nếu có lỗi
        }
    }

    /**
     * Phương thức tìm kiếm chi tiết theo Mã Sản Phẩm Chi Tiết
     */
    public SanPhamChiTietView findById(String maChiTiet) {
        String sql = SELECT_ALL_SQL + " WHERE ct.ma_san_pham_chi_tiet = ?";
        
        // Sử dụng XQuery.getSingleBean() để tự động thực thi truy vấn và ánh xạ
        try {
            return XQuery.getSingleBean(SanPhamChiTietView.class, sql, maChiTiet);
        } catch (RuntimeException e) {
            System.err.println("Lỗi khi tìm sản phẩm chi tiết theo ID:");
            e.printStackTrace();
            return null; // Trả về null nếu có lỗi
        }
    }
    
    // Trong class SanPhamChiTietDAO.java (package dao.impl)

// Thêm biến SQL cho việc cập nhật
private final String UPDATE_TON_KHO_SQL = """
    UPDATE san_pham_chi_tiet 
    SET so_luong_ton = so_luong_ton - ? 
    WHERE ma_san_pham_chi_tiet = ? AND so_luong_ton >= ?
""";

/**
 * Giảm số lượng tồn kho của Sản phẩm chi tiết theo số lượng bán.
 * @param maSPCT Mã Sản phẩm Chi tiết
 * @param soLuongBan Số lượng đã bán trong hóa đơn
 * @return Số lượng bản ghi đã cập nhật (1 nếu thành công)
 */
public int updateSoLuongTon(String maSPCT, int soLuongBan) {
    try {
        // Giá trị tham số: [soLuongBan], [maSPCT], [soLuongBan]
        return XJdbc.executeUpdate(
            UPDATE_TON_KHO_SQL, 
            soLuongBan,
            maSPCT,
            soLuongBan // Dùng để kiểm tra: Tồn kho phải >= số lượng bán
        );
    } catch (Exception e) {
        throw new RuntimeException("Lỗi khi cập nhật tồn kho cho SPCT " + maSPCT, e);
    }
}
// Thêm vào cuối class SanPhamChiTietDAO
// ...

/**
 * Phương thức alias cho findAllDetailed, sử dụng trong các View muốn lấy toàn bộ danh sách.
 * * @return List<SanPhamChiTietView> Danh sách sản phẩm chi tiết.
 */
public List<SanPhamChiTietView> selectAll() {
    return findAllDetailed();
}

public int getSoLuongTonByMa(String maSPCT) {
    // Câu truy vấn chỉ lấy cột so_luong_ton
    String sql = "SELECT so_luong_ton FROM san_pham_chi_tiet WHERE ma_san_pham_chi_tiet = ?";
    
    try {
        // 🔥 SỬ DỤNG PHƯƠNG THỨC getValue ĐÚNG CỦA XJdbc
        // Lấy một giá trị duy nhất (Integer)
        Integer soLuong = XJdbc.getValue(sql, maSPCT);
        
        // Trả về giá trị nếu không null, ngược lại trả về 0 (nếu không tìm thấy SP)
        return soLuong != null ? soLuong : 0;
    } catch (RuntimeException e) {
        // Bắt RuntimeException (vì XJdbc ném RuntimeException)
        System.err.println("Lỗi khi lấy số lượng tồn kho theo mã SPCT: " + maSPCT);
        throw new RuntimeException("Lỗi CSDL khi lấy tồn kho.", e);
    }
}

public List<SanPhamChiTietView> findByName(String keyword) {
    try {
        // Tham số truyền vào phải được bọc trong dấu % để tìm kiếm gần đúng
        String searchPattern = "%" + keyword + "%";
        
        // Sử dụng XQuery.getBeanList() để tự động thực thi truy vấn và ánh xạ
        return XQuery.getBeanList(SanPhamChiTietView.class, SELECT_BY_NAME_SQL, searchPattern);
    } catch (RuntimeException e) {
        System.err.println("Lỗi khi tìm sản phẩm chi tiết theo tên: " + keyword);
        e.printStackTrace();
        return null; // Trả về null nếu có lỗi
    }
}

public List<SanPhamChiTietView> searchProducts(String keyword) {
    try {
        // Tham số truyền vào phải được bọc trong dấu % để tìm kiếm gần đúng
        String searchPattern = "%" + keyword + "%";
        
        // Sử dụng XQuery.getBeanList() để thực thi truy vấn với nhiều tham số
        return XQuery.getBeanList(
            SanPhamChiTietView.class, 
            SEARCH_MULTI_FIELD_SQL, 
            searchPattern, // Tham số 1: sp.ten_san_pham
            searchPattern, // Tham số 2: ms.ten_mau
            searchPattern, // Tham số 3: th.ten_thuong_hieu
            searchPattern  // Tham số 4: ct.ma_vach (Nếu có trong View)
        );
    } catch (RuntimeException e) {
        System.err.println("Lỗi khi tìm sản phẩm theo từ khóa đa trường: " + keyword);
        e.printStackTrace();
        return null; // Trả về null nếu có lỗi
    }
}

/**
 * Tăng tồn kho (Hoàn kho), sử dụng số lượng dương.
 * * @param maSPCT Mã Sản phẩm Chi tiết
 * @param soLuongHoanLai Số lượng cần hoàn lại
 * @return Số lượng bản ghi đã cập nhật (1 nếu thành công)
 */
public int updateSoLuongTonForRefund(String maSPCT, int soLuongHoanLai) {
    try {
        // Tham số truyền vào: [soLuongHoanLai], [maSPCT]
        return XJdbc.executeUpdate(
            UPDATE_TON_KHO_REFUND_SQL, 
            soLuongHoanLai,
            maSPCT
        );
    } catch (Exception e) {
        throw new RuntimeException("Lỗi khi hoàn kho cho SPCT " + maSPCT, e);
    }
}
}