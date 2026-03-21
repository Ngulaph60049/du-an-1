package service;

import dao.impl.ChiTietHoaDonDAO;
import dao.impl.HoaDonDAO;
import entity.ChiTietHoaDon;
import entity.GioHangViewModel;
import entity.SanPhamChiTietView;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;
import java.util.Optional;
import java.math.BigDecimal;


public class BanHangService {

    // Key: Mã Hóa Đơn (String), Value: Danh sách các sản phẩm trong giỏ hàng (List<GioHangViewModel>)
    private Map<String, List<GioHangViewModel>> tatCaGioHang = new HashMap<>();
    
    // SanPhamChiTietService được dùng để KIỂM TRA tồn kho, KHÔNG dùng để GIẢM tồn kho ở đây.
    private SanPhamChiTietService spctService = new SanPhamChiTietService(); 
    
    private ChiTietHoaDonDAO hdctDAO = new ChiTietHoaDonDAO();
    private HoaDonDAO hoaDonDAO = new HoaDonDAO(); 
    private HoaDonService hoaDonService;

    // ----------------------------------------------------
    // PHƯƠNG THỨC HỖ TRỢ CHUNG
    // ----------------------------------------------------
    public void setHoaDonService(HoaDonService hoaDonService) {
        this.hoaDonService = hoaDonService;
    }
    
    private List<GioHangViewModel> getCartForInvoice(String maHoaDon) {
        return tatCaGioHang.computeIfAbsent(maHoaDon, k -> new ArrayList<>());
    }

    // ... (Các phương thức Load và update DB/Map cho HDCT bị loại bỏ vì không cần thiết cho luồng Bán hàng trực tiếp)
    // ... Cần loại bỏ hoặc sửa lại addOrUpdateProductInInvoice nếu bạn chỉ dùng Map trong BanHang

    /** * Tải giỏ hàng từ DB vào bộ nhớ (Map) khi người dùng chọn một hóa đơn.
     * Chỉ dùng cho Hóa đơn chờ đã được lưu trong DB.
     */
    public List<GioHangViewModel> loadAndSetActiveCart(String maHoaDon) {
        if (!tatCaGioHang.containsKey(maHoaDon)) {
            // Tải từ DB
            List<GioHangViewModel> cartFromDB = hdctDAO.selectGioHangViewModelByMaHD(maHoaDon);
            tatCaGioHang.put(maHoaDon, cartFromDB);
        }
        return tatCaGioHang.get(maHoaDon);
    }
    
    // ----------------------------------------------------
    // PHƯƠNG THỨC LOGIC CHÍNH CỦA GIỎ HÀNG (SỬA LỖI TỒN KHO)
    // ----------------------------------------------------

    /** Hỗ trợ fillCartTable: Lấy giỏ hàng hiện tại (cần biết mã hóa đơn đang được chọn). */
    public List<GioHangViewModel> getGioHangList(String maHoaDon) {
        return getCartForInvoice(maHoaDon);
    }

    /**
     * Hỗ trợ addProductToCart (chức năng quét mã/click SP)
     * Chỉ cập nhật GIỎ HÀNG TẠM THỜI (MAP), KHÔNG TRỪ TỒN KHO THỰC TẾ.
     * @return Số lượng tồn kho CÒN LẠI (tồn kho DB gốc - tồn kho trong giỏ hàng).
     */
    public int addProductToCart(String maHoaDon, SanPhamChiTietView productToCart) throws Exception { 
        
        List<GioHangViewModel> gioHangList = getCartForInvoice(maHoaDon);
        String maSPCT = productToCart.getMaSanPhamChiTiet();
        int soLuongCanThem = 1;
        
        // 1. Tính toán Tồn kho hiện tại
        // Lấy số lượng sản phẩm này đang có trong giỏ
        int soLuongTrongGio = gioHangList.stream()
            .filter(item -> item.getMaSanPhamChiTiet().equals(maSPCT))
            .mapToInt(GioHangViewModel::getSoLuongMua)
            .sum();
            
        // Lấy số lượng tồn kho thực tế từ DB
        int soLuongTonDB = spctService.getSoLuongTonHienTai(maSPCT);

        // 2. KIỂM TRA TỒN KHO TRƯỚC KHI THÊM VÀO GIỎ TẠM
        if (soLuongTonDB <= soLuongTrongGio) {
            throw new Exception("Sản phẩm " + productToCart.getTenSanPham() + " đã hết hàng (Tồn kho: " + soLuongTonDB + ").");
        }

        // 3. Cập nhật Giỏ hàng trong bộ nhớ (Map)
        Optional<GioHangViewModel> existingItem = gioHangList.stream()
            .filter(item -> item.getMaSanPhamChiTiet().equals(maSPCT))
            .findFirst();

        if (existingItem.isPresent()) {
            GioHangViewModel item = existingItem.get();
            item.setSoLuongMua(item.getSoLuongMua() + soLuongCanThem);
            item.updateThanhTien(); 
        } else {
            GioHangViewModel newItem = new GioHangViewModel(
                maSPCT,
                productToCart.getTenSanPham(),
                productToCart.getTenKichCo(),
                productToCart.getTenMau(),
                productToCart.getMaVach(),
                productToCart.getGiaBanLe(),
                soLuongCanThem
            );
            gioHangList.add(newItem);
        }
        
        // 4. Cập nhật tổng tiền hóa đơn
        updateInvoiceTotal(maHoaDon);
        
        // 5. Tính TỒN KHO CÒN LẠI (để UI cập nhật)
        // Tồn kho hiển thị trên UI = Tồn kho DB gốc - Tổng số lượng trong giỏ hàng
        int newSoLuongTrongGio = soLuongTrongGio + soLuongCanThem;
        int newSoLuongTonConLai = soLuongTonDB - newSoLuongTrongGio;

        // Trả về TỒN KHO CÒN LẠI (là số lượng chưa được bán, chưa được đưa vào giỏ)
        return newSoLuongTonConLai;
    }

    /**
     * Xóa toàn bộ giỏ hàng và **KHÔNG** hoàn kho (vì chưa trừ kho).
     */
    public void clearCart(String maHoaDon) {
        List<GioHangViewModel> cart = getCartForInvoice(maHoaDon);
        
        if (cart.isEmpty()) {
            return;
        }

        // 🔥 KHÔNG GỌI HOÀN KHO (TANG SO LUONG TON) Ở ĐÂY
        
        // 1. Xóa toàn bộ khỏi Map (giỏ hàng tạm thời)
        cart.clear(); 
        
        // 2. Cập nhật tổng tiền về 0
        updateInvoiceTotal(maHoaDon);
    }

    /**
     * Xóa một sản phẩm khỏi giỏ hàng và **KHÔNG** hoàn kho.
     */
    public void removeProduct(String maHoaDon, int rowIndex) {
        List<GioHangViewModel> gioHangList = getCartForInvoice(maHoaDon);
        
        if (rowIndex >= 0 && rowIndex < gioHangList.size()) {
            // Lấy thông tin sản phẩm để View có thể cập nhật lại Tồn kho trên lưới sản phẩm
            GioHangViewModel itemToRemove = gioHangList.get(rowIndex);
            
            // 1. Xóa khỏi giỏ hàng tạm
            gioHangList.remove(rowIndex);
            
            // 🔥 KHÔNG GỌI HOÀN KHO (TANG SO LUONG TON) Ở ĐÂY
            
            // 2. Cập nhật tổng tiền
            updateInvoiceTotal(maHoaDon);
        }
    }

    /**
     * Giảm số lượng mua của một sản phẩm và **KHÔNG** hoàn kho.
     */
    public boolean decreaseQuantity(String maHoaDon, int rowIndex) {
        List<GioHangViewModel> gioHangList = getCartForInvoice(maHoaDon);

        if (rowIndex >= 0 && rowIndex < gioHangList.size()) {
            GioHangViewModel item = gioHangList.get(rowIndex);
            int newQuantity = item.getSoLuongMua() - 1;

            if (newQuantity <= 0) {
                gioHangList.remove(rowIndex); // Xóa khỏi giỏ nếu về 0
            } else {
                item.setSoLuongMua(newQuantity);
                item.updateThanhTien();
            }
            
            // 🔥 KHÔNG GỌI HOÀN KHO (TANG SO LUONG TON) Ở ĐÂY
            
            // Cập nhật tổng tiền hóa đơn sau khi thay đổi
            updateInvoiceTotal(maHoaDon);
            
            return true;
        }
        return false;
    }

    // ----------------------------------------------------
    // PHƯƠNG THỨC HỖ TRỢ KHÁC
    // ----------------------------------------------------
    
    /** Xóa giỏ hàng của một hóa đơn cụ thể khỏi bộ nhớ tạm (Map). */
    public boolean removeInvoiceCartFromMap(String maHoaDon) {
        return tatCaGioHang.remove(maHoaDon) != null;
    }
    
    /** Tính tổng tiền hàng (sau giảm/sau chiết khấu) dựa trên giỏ hàng hiện tại. */
    public BigDecimal calculateFinalCartTotal(String maHD) {
        List<GioHangViewModel> cart = getGioHangList(maHD); 
        BigDecimal finalTotal = BigDecimal.ZERO;
        
        for (GioHangViewModel item : cart) {
            // Cộng dồn item.getThanhTien() (Đã tính giảm giá/chiết khấu trên SP)
            finalTotal = finalTotal.add(item.getThanhTien());
        }
        return finalTotal;
    }

    /** * Cập nhật Tổng tiền Hóa đơn vào HoaDonService (đã được tính sau khi giảm giá trên SP).
     * Giá trị này sẽ được lưu vào thuộc tính Tổng tiền SAU GIẢM SP (tức là TONG_TIEN_HANG).
     */
    public void updateInvoiceTotal(String maHD) {
        BigDecimal totalAmountAfterDiscount = calculateFinalCartTotal(maHD);
        
        // Gọi HoaDonService để cập nhật vào đối tượng HoaDon trong Cache
        if (hoaDonService != null) {
            hoaDonService.updateTongThanhToan(maHD, totalAmountAfterDiscount); 
        }
    }

    /** Cập nhật giá trị giảm giá tổng (mã KM, voucher) cho hóa đơn. */
    public void updateInvoiceDiscountAmount(String maHD, BigDecimal giamGiaTong) {
        if (hoaDonService != null) {
            hoaDonService.updateGiamGiaHoaDon(maHD, giamGiaTong);
        }
    }

    // Các phương thức khác...
    public List<GioHangViewModel> loadCartByInvoiceMa(String maHoaDon) {
        return hdctDAO.selectGioHangViewModelByMaHD(maHoaDon);
    }
    
    public boolean isCartEmpty(String maHoaDon) {
        return getCartForInvoice(maHoaDon).isEmpty();
    }
    
    // Phương thức này không còn cần thiết nếu bạn chỉ dùng updateInvoiceTotal(String maHD)
    // public void TinhVaLuuTongTienGoc(String maHD) { ... }
}