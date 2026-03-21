package service;

import dao.impl.ChiTietHoaDonDAO;
import dao.impl.HoaDonDAO;
import dao.impl.SanPhamChiTietDAO; // Cần thiết để gọi updateSoLuongTon
import entity.ChiTietHoaDon;
import entity.GioHangViewModel;
import entity.HoaDon;
import util.XJdbc; // QUAN TRỌNG: Cần cho Quản lý Transaction

import java.math.BigDecimal;
import java.sql.Date;
import java.util.List;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;
import java.math.RoundingMode;

public class HoaDonService {
    
    // --- Khai báo DAO ---
    
    private HoaDonDAO hoaDonDAO = new HoaDonDAO();
    private ChiTietHoaDonDAO chiTietHoaDonDAO = new ChiTietHoaDonDAO();
    // Khai báo SanPhamChiTietDAO để thực hiện TRỪ TỒN KHO khi thanh toán
    private SanPhamChiTietDAO sanPhamChiTietDAO = new SanPhamChiTietDAO(); 
    
    // Cache: Lưu trữ các đối tượng Hóa đơn chờ đang được giao dịch
    private Map<String, HoaDon> pendingInvoiceObjects = new HashMap<>(); 
    
    // Khai báo BanHangService để tương tác với Giỏ hàng tạm thời
    private BanHangService banHangService;

    private final String MA_KHACH_LE = "KL000";
    private final String TRANG_THAI_CHO = "Hóa đơn chờ";

    
    public void setBanHangService(BanHangService banHangService) {
        this.banHangService = banHangService;
    }

    // ----------------------------------------------------
    // PHƯƠNG THỨC HỖ TRỢ CHUNG
    // ----------------------------------------------------
    
    /**
     * Chuyển đổi GioHangViewModel thành ChiTietHoaDon Entity.
     * @param maHD Mã hóa đơn.
     * @param item Đối tượng GioHangViewModel.
     * @return Đối tượng ChiTietHoaDon đã được ánh xạ.
     */
    private ChiTietHoaDon mapViewModelToHDCT(String maHD, GioHangViewModel item) {
        ChiTietHoaDon hdct = new ChiTietHoaDon();
        hdct.setMaHoaDon(maHD);
        hdct.setMaSanPhamChiTiet(item.getMaSanPhamChiTiet());
        hdct.setSoLuong(item.getSoLuongMua());
        
        // DonGiaBan là giá niêm yết ban đầu
        hdct.setDonGiaBan(item.getDonGiaBanLe()); 
        
        // DonGiaSauGiamSanPham là đơn giá sau khi áp dụng giảm giá trên sản phẩm (nếu có)
        hdct.setDonGiaSauGiamSanPham(item.getDonGiaSauGiam()); 
        
        // TienGiamGiaSanPham = (DonGiaBan - DonGiaSauGiam) * SoLuong
        BigDecimal tienGiamGia = item.getDonGiaBanLe().subtract(item.getDonGiaSauGiam())
                                            .multiply(new BigDecimal(item.getSoLuongMua()));
        // Làm tròn tiền giảm giá về 0 chữ số thập phân (tùy theo quy tắc kinh doanh)
        hdct.setTienGiamGiaSanPham(tienGiamGia.setScale(0, RoundingMode.HALF_UP));
        
        return hdct;
    }

    // ----------------------------------------------------
    // PHƯƠNG THỨC TƯƠNG TÁC DB
    // ----------------------------------------------------
    
    /** Hỗ trợ đếm số lượng hóa đơn chờ. */
    public int countPendingInvoices() {
        try {
            return hoaDonDAO.countByStatus(TRANG_THAI_CHO); 
        } catch (Exception e) {
            System.err.println("Lỗi khi đếm hóa đơn chờ:");
            e.printStackTrace();
            return 0;
        }
    }

    /** Hỗ trợ loadPendingInvoices: Lấy tất cả hóa đơn trạng thái "Hóa đơn chờ". */
    public List<HoaDon> getAllPendingInvoices() {
        // Giả định hoaDonDAO.findAll() lấy được tất cả Hóa đơn từ DB
        return hoaDonDAO.findAll().stream()
                .filter(hd -> TRANG_THAI_CHO.equalsIgnoreCase(hd.getTrangThaiThanhToan()))
                .collect(Collectors.toList());
    }
    
    /** Tìm Hóa đơn theo mã, ưu tiên từ Cache. */
    public HoaDon findByMaHD(String maHD) {
        // 1. Kiểm tra Cache trước
        if (pendingInvoiceObjects.containsKey(maHD)) {
            return pendingInvoiceObjects.get(maHD);
        }
        
        // 2. Nếu không có trong Cache, tải từ DB
        HoaDon hd = hoaDonDAO.findByMaHD(maHD); 
        
        // 3. Nếu tìm thấy và là Hóa đơn chờ, lưu vào Cache
        if (hd != null && TRANG_THAI_CHO.equalsIgnoreCase(hd.getTrangThaiThanhToan())) {
            pendingInvoiceObjects.put(maHD, hd);
        }
        return hd;
    }
    
    /** Hỗ trợ jTable5MouseClicked: Tải chi tiết giỏ hàng của Hóa đơn từ DB. */
    public List<GioHangViewModel> loadCartItemsFromInvoice(String maHD) {
        return chiTietHoaDonDAO.selectGioHangViewModelByMaHD(maHD);
    }
    
    /** Hỗ trợ jButton2ActionPerformed: Tạo và lưu Hóa đơn mới vào DB. */
    public HoaDon createHoaDonMoi(String maNV, String maKHLe) throws Exception {
        HoaDon hd = new HoaDon();
        
        hd.setMaHoaDon(hoaDonDAO.generateNewMaHD()); 
        hd.setMaNhanVien(maNV);
        hd.setMaKhachHang(maKHLe);
        hd.setNgayLap(new Date(System.currentTimeMillis()));
        hd.setTrangThaiThanhToan(TRANG_THAI_CHO);
        hd.setGiamGiaHoaDon(BigDecimal.ZERO); // Mặc định giảm giá 0
        
        hoaDonDAO.insert(hd); // Lưu vào DB
    
        // Lưu đối tượng HD vào Cache sau khi tạo
        pendingInvoiceObjects.put(hd.getMaHoaDon(), hd); 
        
        return hd; 
    }

    /** Hỗ trợ cập nhật Mã Khách hàng cho Hóa đơn. */
    public void updateKhachHangForInvoice(String maHD, String maKH) throws Exception {
        // 1. Cập nhật vào DB
        hoaDonDAO.updateMaKhachHang(maKH, maHD);
        
        // 2. Cập nhật vào Cache
        HoaDon hd = pendingInvoiceObjects.get(maHD);
        if (hd != null) {
            hd.setMaKhachHang(maKH);
        }
    }
    
    /** Hỗ trợ cập nhật Tổng tiền Hóa đơn (sau giảm giá) vào DB. */
    public void updateTongThanhToan(String maHD, BigDecimal tongTien) {
        hoaDonDAO.updateTongThanhToan(maHD, tongTien); 
    }
    
    /** * Hỗ trợ cập nhật giá trị giảm giá Hóa đơn vào Cache (chưa lưu DB).
     * Giá trị này sẽ được lưu DB khi hoàn tất thanh toán.
     */
    public void updateGiamGiaHoaDon(String maHD, BigDecimal giamGia) {
        HoaDon hd = pendingInvoiceObjects.get(maHD); 
        
        if (hd != null) {
            hd.setGiamGiaHoaDon(giamGia);
            // Không cần lưu DB ở đây vì nó sẽ được lưu trong completePayment
        } else {
            System.err.println("Lỗi: Không tìm thấy Hóa đơn " + maHD + " trong Cache để cập nhật giảm giá.");
        }
    }

    // ----------------------------------------------------
    // 🔥 PHƯƠNG THỨC QUAN TRỌNG: XỬ LÝ TRANSACTION THANH TOÁN 🔥
    // ----------------------------------------------------
    
    /**
     * Xử lý toàn bộ giao dịch thanh toán: Cập nhật HĐ, Lưu Chi tiết HĐ, 
     * Cập nhật Tồn kho, và Dọn dẹp Cache.
     * * @param hoaDon Đối tượng HoaDon đã được điền đầy đủ thông tin thanh toán cuối cùng.
     * @param maHD Mã hóa đơn cần hoàn tất.
     */
    public void completePayment(HoaDon hoaDon, String maHD) throws Exception {
        try {
            // Lấy giỏ hàng từ bộ nhớ tạm (Map) của BanHangService.
            List<GioHangViewModel> cartItems = banHangService.getGioHangList(maHD);

            if (cartItems.isEmpty()) {
                throw new Exception("Giỏ hàng của hóa đơn " + maHD + " đang trống. Không thể thanh toán.");
            }

            // 🔥 1. BẮT ĐẦU TRANSACTION
            XJdbc.beginTransaction(); 

            // 2. Cập nhật thông tin Hóa đơn chính (UPDATE Payment Info, Status)
            int rowsUpdated = hoaDonDAO.updatePaymentInfo(hoaDon);
            if (rowsUpdated == 0) {
                // Nếu Hóa đơn chính không cập nhật được, hủy bỏ (Rollback)
                throw new Exception("Lỗi: Không tìm thấy Hóa đơn " + maHD + " để hoàn tất.");
            }

            // ---------------------------------------------------------------------
            // 🔥 BƯỚC 3: LẶP, LƯU CHI TIẾT HĐ VÀ TRỪ TỒN KHO CUỐI CÙNG
            // ---------------------------------------------------------------------
            for (GioHangViewModel item : cartItems) {
                
                // 3a. TẠO MÃ CHI TIẾT HÓA ĐƠN MỚI
                String newMaHDCT = chiTietHoaDonDAO.generateNewMaHDCT(); 
                
                // 3b. ÁNH XẠ DỮ LIỆU và GÁN MÃ MỚI
                ChiTietHoaDon hdct = mapViewModelToHDCT(maHD, item);
                hdct.setMaChiTietHoaDon(newMaHDCT); 
                
                // 3c. GHI VÀO DB BẢNG CHITIETHOADON (INSERT)
                chiTietHoaDonDAO.insert(hdct); 

                // 3d. CẬP NHẬT TRỪ TỒN KHO CUỐI CÙNG (Lần duy nhất trong DB)
                int tonKhoUpdated = sanPhamChiTietDAO.updateSoLuongTon(
                    item.getMaSanPhamChiTiet(), 
                    item.getSoLuongMua()
                );
                
                // Kiểm tra an toàn tồn kho (dù đã kiểm tra trong BanHangService)
                if (tonKhoUpdated == 0) {
                    // Nếu tồn kho không đủ, ném lỗi để kích hoạt Rollback
                    throw new Exception("Tồn kho sản phẩm " + item.getTenSanPham() + " không đủ số lượng " + item.getSoLuongMua() + ".");
                }
            }
            // ---------------------------------------------------------------------

            // 🔥 4. KẾT THÚC TRANSACTION (COMMIT)
            XJdbc.commitTransaction();

            // 5. Dọn dẹp bộ nhớ tạm (Chỉ sau khi COMMIT thành công)
            banHangService.removeInvoiceCartFromMap(maHD); // Xóa giỏ hàng tạm thời
            
            if (pendingInvoiceObjects.containsKey(maHD)) {
                pendingInvoiceObjects.remove(maHD); // Xóa hóa đơn khỏi cache
            }

        } catch (Exception e) {
            // 🔥 6. ROLLBACK nếu có lỗi
            XJdbc.rollbackTransaction();
            // Ném lỗi chi tiết ra để Controller/UI thông báo cho người dùng
            throw new Exception("Lỗi trong quá trình thanh toán, giao dịch bị hủy: " + e.getMessage(), e);
        } finally {
            // Đảm bảo kết nối được đóng và Auto-Commit được khôi phục
            XJdbc.endTransaction(); 
        }
    }
    
    /**
     * Hỗ trợ xóa Hóa đơn chờ và chi tiết bằng Transaction (nếu cần hoàn tác).
     * Giả định logic hoàn trả tồn kho nếu đã trừ sớm nằm trong BanHangService.
     * @param maHD Mã Hóa đơn cần xóa.
     */
    public void deleteHoaDon(String maHD) throws Exception {
        try {
            // 🔥 1. BẮT ĐẦU TRANSACTION
            XJdbc.beginTransaction(); 

            // -----------------------------------------------------------
            // 🔥 BƯỚC BỔ SUNG: HOÀN TRẢ TỒN KHO (ROLLBACK STOCK)
            // -----------------------------------------------------------
            
            // 2a. Lấy danh sách sản phẩm và số lượng cần hoàn trả từ Chi tiết Hóa đơn
            // Giả định ChiTietHoaDonDAO có phương thức lấy CTHD theo MaHD
            List<ChiTietHoaDon> chiTietList = chiTietHoaDonDAO.findByMaHoaDon(maHD);
            
            // 2b. Lặp qua danh sách và hoàn trả tồn kho
           for (ChiTietHoaDon ct : chiTietList) {
    
    // 🔥 SỬ DỤNG PHƯƠNG THỨC MỚI ĐÃ TẠO TRONG DAO
    int rowsAffected = sanPhamChiTietDAO.updateSoLuongTonForRefund(
        ct.getMaSanPhamChiTiet(), 
        ct.getSoLuong() // Truyền số lượng dương (số lượng đã bán) để cộng lại
    );
    
    if (rowsAffected == 0) {
        throw new Exception("Lỗi: Không thể hoàn trả tồn kho cho sản phẩm " + ct.getMaSanPhamChiTiet() + ". Có thể mã sản phẩm chi tiết không tồn tại.");
    }
}
            // -----------------------------------------------------------

            // 3. XÓA TẤT CẢ CHI TIẾT HÓA ĐƠN
            chiTietHoaDonDAO.deleteByMaHD(maHD); 
            
            // 4. XÓA HÓA ĐƠN CHÍNH
            int hoaDonDeleted = hoaDonDAO.delete(maHD); 
            
            if (hoaDonDeleted == 0) {
                throw new Exception("Không tìm thấy Hóa đơn " + maHD + " để xóa."); 
            }
            
            // 🔥 5. COMMIT nếu thành công
            XJdbc.commitTransaction(); 
            
            // 6. Dọn dẹp cache (Chỉ sau khi COMMIT thành công)
            banHangService.removeInvoiceCartFromMap(maHD); 
            if (pendingInvoiceObjects.containsKey(maHD)) {
                pendingInvoiceObjects.remove(maHD); 
            }

        } catch (Exception e) {
            // 🔥 7. ROLLBACK nếu có lỗi
            XJdbc.rollbackTransaction();
            // Ném lỗi chi tiết ra để Controller/UI thông báo cho người dùng
            throw new Exception("Lỗi khi hủy/xóa hóa đơn, giao dịch bị hủy: " + e.getMessage(), e);
        } finally {
            XJdbc.endTransaction(); // Khôi phục Auto-Commit
        }
    }
}