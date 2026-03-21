package dao.impl;

import entity.ChiTietHoaDon;
import entity.GioHangViewModel;
import util.XJdbc;
import java.math.BigDecimal;
import java.sql.ResultSet;
import java.util.List;
import java.util.ArrayList;
import java.sql.SQLException;

public class ChiTietHoaDonDAO {
    // Trong ChiTietHoaDonDAO.java
private final String SELECT_BY_MA_HD = "SELECT * FROM chi_tiet_hoa_don WHERE ma_hoa_don = ?"; // Thêm dòng này
// CŨ:
// private final String INSERT_HDCT = "INSERT INTO chi_tiet_hoa_don (ma_hoa_don, ma_san_pham_chi_tiet, so_luong, don_gia_ban, don_gia_sau_giam_san_pham, tien_giam_gia_san_pham) VALUES (?, ?, ?, ?, ?, ?)";

// MỚI: Bổ sung 'ma_chi_tiet_hoa_don' vào danh sách cột và thêm '?' vào VALUES
private final String INSERT_HDCT = "INSERT INTO chi_tiet_hoa_don (ma_chi_tiet_hoa_don, ma_hoa_don, ma_san_pham_chi_tiet, so_luong, don_gia_ban, don_gia_sau_giam_san_pham, tien_giam_gia_san_pham) VALUES (?, ?, ?, ?, ?, ?, ?)";
    
    // Câu lệnh SQL: Chỉ INSERT các trường cơ bản khi thêm sản phẩm lần đầu
    
    
    // Câu lệnh SQL: Cập nhật số lượng khi sản phẩm đã có trong hóa đơn
    private final String UPDATE_HDCT_SO_LUONG = "UPDATE chi_tiet_hoa_don SET so_luong = ?, don_gia_sau_giam_san_pham = ?, tien_giam_gia_san_pham = ? WHERE ma_hoa_don = ? AND ma_san_pham_chi_tiet = ?";
    
    // Câu lệnh SQL: Tìm chi tiết hóa đơn theo Mã HĐ và Mã SPCT
    private final String SELECT_BY_MAHD_AND_MASPCT = "SELECT * FROM chi_tiet_hoa_don WHERE ma_hoa_don = ? AND ma_san_pham_chi_tiet = ?";

    // Xóa chi tiết hóa đơn
    private final String DELETE_HDCT = "DELETE FROM chi_tiet_hoa_don WHERE ma_hoa_don = ? AND ma_san_pham_chi_tiet = ?";
    
    // 🔥 CÂU LỆNH TÍNH TỔNG TIỀN HÀNG (GIÁ GỐC * SỐ LƯỢNG) CHO HÓA ĐƠN CHỜ 🔥
    private final String SELECT_TONG_TIEN_HANG = "SELECT SUM(so_luong * don_gia_ban) FROM chi_tiet_hoa_don WHERE ma_hoa_don = ?";
    
    
    private final String SELECT_GIO_HANG_VIEW = """
        SELECT 
            hdct.ma_san_pham_chi_tiet,
            sp.ten_san_pham,
            kc.ten_kich_co,
            m.ten_mau, 
            ctsp.ma_vach,
            
            hdct.don_gia_sau_giam_san_pham AS gia_hien_tai, 
            hdct.so_luong
        FROM chi_tiet_hoa_don hdct
        JOIN san_pham_chi_tiet ctsp ON hdct.ma_san_pham_chi_tiet = ctsp.ma_san_pham_chi_tiet 
        JOIN san_pham sp ON ctsp.ma_san_pham = sp.ma_san_pham
        JOIN kich_co kc ON ctsp.ma_kich_co = kc.ma_kich_co
        JOIN mau_sac m ON ctsp.ma_mau = m.ma_mau 
        WHERE hdct.ma_hoa_don = ?
    """;
    
    // Trong dao.impl.ChiTietHoaDonDAO.java

private final String DELETE_ALL_BY_MAHD = "DELETE FROM chi_tiet_hoa_don WHERE ma_hoa_don = ?";

public int deleteByMaHD(String maHD) {
    return XJdbc.executeUpdate(DELETE_ALL_BY_MAHD, maHD);
}
    
    // Phương thức ánh xạ ResultSet (giữ nguyên)
    private ChiTietHoaDon mapResultSetToHDCT(ResultSet rs) throws SQLException {
        ChiTietHoaDon hdct = new ChiTietHoaDon();
        hdct.setMaChiTietHoaDon(rs.getString("ma_chi_tiet_hoa_don"));
        hdct.setMaHoaDon(rs.getString("ma_hoa_don"));
        hdct.setMaSanPhamChiTiet(rs.getString("ma_san_pham_chi_tiet"));
        hdct.setSoLuong(rs.getInt("so_luong"));
        hdct.setDonGiaBan(rs.getBigDecimal("don_gia_ban"));
        hdct.setDonGiaSauGiamSanPham(rs.getBigDecimal("don_gia_sau_giam_san_pham"));
        hdct.setTienGiamGiaSanPham(rs.getBigDecimal("tien_giam_gia_san_pham"));
        return hdct;
    }
    
    //--- CRUD Methods ---
    
    /**
     * Tìm kiếm chi tiết hóa đơn đã tồn tại.
     */
    public ChiTietHoaDon findByMaHDAndMaSPCT(String maHD, String maSPCT) {
        try (ResultSet rs = XJdbc.executeQuery(SELECT_BY_MAHD_AND_MASPCT, maHD, maSPCT)) {
            if (rs.next()) {
                return mapResultSetToHDCT(rs);
            }
            return null;
        } catch (SQLException ex) {
            throw new RuntimeException(ex);
        }
    }
    
    /**
     * Thêm mới Chi tiết Hóa đơn.
     */
   // Trong ChiTietHoaDonDAO.java

/**
 * Thêm mới Chi tiết Hóa đơn. (Đã bổ sung ma_chi_tiet_hoa_don)
 */
public int insert(ChiTietHoaDon hdct) {
    return XJdbc.executeUpdate(INSERT_HDCT,
        // 🔥 BỔ SUNG MÃ CHI TIẾT HÓA ĐƠN
        hdct.getMaChiTietHoaDon(), 
        
        hdct.getMaHoaDon(),
        hdct.getMaSanPhamChiTiet(),
        hdct.getSoLuong(),
        hdct.getDonGiaBan(),
        hdct.getDonGiaSauGiamSanPham(),
        hdct.getTienGiamGiaSanPham()
    );
}
    
    /**
     * Cập nhật số lượng, đơn giá sau giảm và tiền giảm giá cho Chi tiết HĐ đã tồn tại.
     */
    public int update(ChiTietHoaDon hdct) {
        return XJdbc.executeUpdate(UPDATE_HDCT_SO_LUONG,
            hdct.getSoLuong(),
            hdct.getDonGiaSauGiamSanPham(),
            hdct.getTienGiamGiaSanPham(),
            hdct.getMaHoaDon(),
            hdct.getMaSanPhamChiTiet()
        );
    }
    
    public int delete(String maHD, String maSPCT) {
        return XJdbc.executeUpdate(DELETE_HDCT, maHD, maSPCT);
    }

    //--- Business Logic Methods ---

    /**
     * Tính tổng TIỀN HÀNG (GIÁ GỐC X SỐ LƯỢNG) của tất cả Chi tiết Hóa đơn theo Mã Hóa đơn.
     * 🔥 Phương thức này được dùng để UPDATE tổng tiền hàng cho Hóa đơn chính (Hóa đơn chờ). 🔥
     */
    public BigDecimal calculateTotalAmountByMaHD(String maHD) {
      try {
          // Dùng SELECT_TONG_TIEN_HANG để tính tổng tiền HÀNG (Giá gốc)
          BigDecimal total = (BigDecimal) XJdbc.getValue(SELECT_TONG_TIEN_HANG, maHD);
          
          return (total != null) ? total : BigDecimal.ZERO;
      } catch (Exception e) {
          throw new RuntimeException("Lỗi khi tính tổng tiền Hóa đơn: " + maHD, e); 
      }
    }
    
    /**
     * Lấy danh sách sản phẩm trong giỏ hàng (Chi tiết HĐ) dưới dạng ViewModel cho giao diện.
     */
    public List<GioHangViewModel> selectGioHangViewModelByMaHD(String maHD) {
      List<GioHangViewModel> list = new ArrayList<>();
      try (ResultSet rs = XJdbc.executeQuery(SELECT_GIO_HANG_VIEW, maHD)) {
          while (rs.next()) {
              GioHangViewModel item = new GioHangViewModel(
                  rs.getString("ma_san_pham_chi_tiet"),
                  rs.getString("ten_san_pham"),
                  rs.getString("ten_kich_co"),
                  rs.getString("ten_mau"),
                  rs.getString("ma_vach"),
                  // Dùng ALIAS 'gia_hien_tai' (là don_gia_sau_giam_san_pham)
                  rs.getBigDecimal("gia_hien_tai"), 
                  rs.getInt("so_luong")
              );
              // Tính toán Thành tiền dựa trên số lượng và giá hiện tại
              item.updateThanhTien();    
              list.add(item);
          }
          } catch (SQLException ex) {
              ex.printStackTrace(); // 🚨 In stack trace ra console để debug 🚨
          throw new RuntimeException("Lỗi khi tải giỏ hàng cho Hóa đơn: " + maHD, ex);
              
          }
          return list;
      }
    
    // Trong dao.impl.ChiTietHoaDonDAO.java (Thêm vào cuối class)

/**
 * Tự động tạo mã Chi Tiết Hóa Đơn mới (ví dụ: CTHD001, CTHD002...)
 * @return Mã CTHD mới
 */
// Trong dao.impl.ChiTietHoaDonDAO.java

// Trong dao.impl.ChiTietHoaDonDAO.java

/**
 * Tự động tạo mã Chi Tiết Hóa Đơn mới (ví dụ: CTHD001, CTHD002...)
 * * Sửa lỗi: Sử dụng .trim() để loại bỏ khoảng trắng thừa từ CSDL (khi dùng kiểu CHAR), 
 * ngăn lỗi NumberFormatException.
 * * @return Mã CTHD mới
 */
public String generateNewMaHDCT() {
    // Câu lệnh SQL để lấy mã CTHD lớn nhất hiện tại
    String sql = "SELECT MAX(ma_chi_tiet_hoa_don) FROM chi_tiet_hoa_don";
    
    try {
        String maxMa = XJdbc.getValue(sql);
        
        if (maxMa == null || maxMa.isEmpty()) {
            return "CTHD001"; // Khởi tạo mã đầu tiên
        }
        
        // 1. Loại bỏ khoảng trắng thừa (ví dụ: "CTHD016   " -> "CTHD016")
        String trimmedMaxMa = maxMa.trim(); 
        
        // 2. Cắt chuỗi để lấy phần số (ví dụ: "CTHD016" -> "016")
        // Giả định mã luôn bắt đầu bằng 'CTHD' (4 ký tự)
        String numberPart = trimmedMaxMa.substring(4);
        
        // 3. Chuyển đổi thành số nguyên và tăng lên 1
        int num = Integer.parseInt(numberPart) + 1;
        
        // 4. Định dạng lại thành chuỗi (ví dụ: 17 -> "CTHD017")
        // Sử dụng %03d để đảm bảo luôn có 3 chữ số (001, 010, 100)
        return String.format("CTHD%03d", num);
        
    } catch (NumberFormatException e) {
        // Lỗi này xảy ra khi phần còn lại sau .substring(4) không thể chuyển thành số (dữ liệu sai định dạng)
        System.err.println("Lỗi FATAL: Dữ liệu mã chi tiết hóa đơn trong DB không hợp lệ.");
        // Ném RuntimeException để HoaDonService bắt được và kích hoạt Rollback
        throw new RuntimeException("Lỗi khi tạo mã chi tiết hóa đơn mới: Dữ liệu mã HDCT bị lỗi định dạng.", e);
    } catch (Exception e) {
        // Lỗi CSDL khác (ví dụ: lỗi kết nối, lỗi SQL)
        System.err.println("Lỗi CSDL khi lấy MAX Ma CTHD: " + e.getMessage());
        throw new RuntimeException("Lỗi khi tạo mã chi tiết hóa đơn mới.", e);
    }
}

public List<ChiTietHoaDon> findByMaHoaDon(String maHD) {
        List<ChiTietHoaDon> list = new ArrayList<>();
        try (ResultSet rs = XJdbc.executeQuery(SELECT_BY_MA_HD, maHD)) {
            while (rs.next()) {
                list.add(mapResultSetToHDCT(rs));
            }
            return list;
        } catch (SQLException ex) {
            System.err.println("Lỗi khi tìm CTHD theo Mã HD: " + maHD);
            throw new RuntimeException("Lỗi CSDL khi truy vấn chi tiết hóa đơn.", ex);
        }
    }

}