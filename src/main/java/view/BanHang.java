/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package view;


import dao.impl.SanPhamChiTietDAO;
import service.BanHangService;
import entity.GioHangViewModel;
import entity.HoaDon;
import entity.KhachHang;
import entity.SanPhamChiTietView;
import ho_tro.ProductItemPanel;
import java.awt.Component;
import java.awt.Container;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.Window;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.List;
import java.util.Locale;
import java.util.Vector;
import javax.swing.BorderFactory;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import service.HoaDonService;
import service.KhachHangService;
import util.MsgBox;
import util.Placeholder;



/**
 *
 * @author Lenovo
 */
public class BanHang extends javax.swing.JPanel {
    
  private final String MA_KHACH_LE = "KL000";
  private final int MAX_PENDING_INVOICES = 5;
  private String rawDiscountRule = "";
    private SanPhamChiTietDAO sanPhamChiTietDAO = new SanPhamChiTietDAO();
   private HoaDonService hoaDonService;
private BanHangService banHangService;
    private KhachHangService khachHangService = new KhachHangService();
    private BigDecimal totalDiscountApplied = BigDecimal.ZERO;
   

    // --- BIẾN TRẠNG THÁI ---
    private HoaDon currentHoaDon; // Hóa đơn chờ hiện tại đang giao dịch
    private KhachHang currentKhachHang; // Khách hàng của hóa đơn
    // Giả định: Mã NV đang đăng nhập
    private final String MA_NHAN_VIEN_TEST = "NV001";
    // Các thành phần JTable Model
    private DefaultTableModel cartTableModel; // Model cho jTable5 (Giỏ hàng)
    private DefaultTableModel pendingInvoicesModel; // Model cho jTable6 (Hóa đơn chờ)
    private javax.swing.JTextField txtGiaTriGiamGia; // Tên thật của ô text trong Panel Bán hàng
    private javax.swing.JTextField giaTriGiamGia; 
    private String maKhuyenMaiApDung; // Thuộc tính để lưu Mã KM đã chọn
    
  
    
    
    public BanHang() {
        initComponents();
        
        hoaDonService = new HoaDonService();
    banHangService = new BanHangService();
    
    // 2. Tiêm chéo (Phá vỡ vòng lặp)
    hoaDonService.setBanHangService(banHangService);
    banHangService.setHoaDonService(hoaDonService);
// Trong view.BanHang.java, bên trong constructor của form Bán hàng hoặc hàm initComponents()

jTextFieldTienKhachDua.getDocument().addDocumentListener(new DocumentListener() {
    @Override
    public void insertUpdate(DocumentEvent e) {
        calculateTienThua();
    }

    @Override
    public void removeUpdate(DocumentEvent e) {
        calculateTienThua();
    }

    @Override
    public void changedUpdate(DocumentEvent e) {
        calculateTienThua();
    }
});

// Trong view.BanHang.java, bên trong constructor hoặc hàm initComponents()

jButton7.addActionListener(new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {
        processPayment();
    }
});
        
        Placeholder.setupPlaceholder(txtTimKiemSanPham, "Tìm kiếm tên, màu sắc, kích cỡ, công dụng...");
        jTextFieldTienKhachDua.setVisible(false);
        jLabelTienThua.setVisible(false);
        jLabel42.setVisible(false);
        jLabel43.setVisible(false);
        
      // Đã đảo ngược: jTable5 là HĐ chờ, jTable6 là Giỏ hàng
        initPendingInvoicesTable(); 
        initCartTable();
        
        loadProductList();
        loadPendingInvoices();
        
        disableInvoiceFields();
        if (ho_tro.XacThuc.isLoggedIn()) {
        String maNV = ho_tro.XacThuc.user().getMaNhanVien();
        String tenNV = ho_tro.XacThuc.user().getTenNhanVien();
        
        // Gán tên nhân viên thực tế vào JLabel
       tenNhanVien.setText(tenNV + " (" + maNV.trim() + ")");
        
        // Cập nhật biến MA_NHAN_VIEN_TEST (Nếu bạn vẫn cần dùng biến này)
        // Lưu ý: Nếu lớp Nhân Viên không phải là final, bạn nên sử dụng
        // một biến non-final ở cấp class để lưu mã NV thực tế
        
    } else {
        tenNhanVien.setText("Không rõ (Chưa đăng nhập)");
        // Hoặc xử lý lỗi
    }
        jButton2.setEnabled(true); // Nút Tạo Hóa đơn luôn hoạt động
       
    }
    // Trong view.BanHang.java

private void calculateTienThua() {
    try {
        // 🔥 SỬ DỤNG cleanAndParse() để loại bỏ định dạng trước khi tính toán
        BigDecimal tongTienThanhToan = cleanAndParse(tongtiensauchietkhau.getText()); 
        BigDecimal tienKhachDua = cleanAndParse(jTextFieldTienKhachDua.getText()); // Cũng cần cleanAndParse
        
        BigDecimal tienThua = tienKhachDua.subtract(tongTienThanhToan);

        // 🔥 SỬ DỤNG formatCurrency() khi hiển thị kết quả
        jLabelTienThua.setText(formatCurrency(tienThua)); 
    } catch (Exception e) { // Catch Exception chung để bắt cả NumberFormatException
        // Xử lý nếu nhập không phải số hoặc để trống
        jLabelTienThua.setText("0.00"); 
    }
}

   
    // --- PHƯƠNG THỨC KHỞI TẠO BẢNG ĐÃ ĐẢO NGƯỢC ---

    // jTable5: Hóa đơn chờ
    private void initPendingInvoicesTable() {
        String[] columns = {
            "Mã HĐ", "Tên Khách hàng", "Ngày lập", "Tổng tiền", "Trạng thái"
        };
        pendingInvoicesModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        // Gán cho jTable5
        jTable5.setModel(pendingInvoicesModel); 
        
        // Thêm sự kiện click chuột để load hóa đơn chờ
        jTable5.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable5MouseClicked(evt); // Đổi tên phương thức sự kiện
            }
        });
    }

    // jTable6: Giỏ hàng
    private void initCartTable() {
        String[] columns = {
            "Mã Biến thể", "Tên sản phẩm", "Kích cỡ", "Màu sắc", "Số lượng", "Đơn giá", "Thành tiền"
        };
        cartTableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        // Gán cho jTable6
        jTable6.setModel(cartTableModel); 
    }

    // --- CÁC PHƯƠNG THỨC CẬP NHẬT GIAO DIỆN ĐÃ ĐỔI TÊN JTABLES ---
    
   // Trong class view.BanHang.java

/**
 * Tải danh sách sản phẩm lên pnlProductList.
 * @param productList Danh sách sản phẩm cần hiển thị.
 */
public void loadProductList(List<SanPhamChiTietView> productList) {
    pnlProductList.removeAll();
    pnlProductList.setLayout(new GridLayout(0, 4, 10, 10));
    pnlProductList.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

    if (productList != null && !productList.isEmpty()) {
        for (SanPhamChiTietView product : productList) {
            ProductItemPanel itemPanel = new ProductItemPanel(product, this);
            pnlProductList.add(itemPanel);
        }
    } else {
        pnlProductList.setLayout(new FlowLayout(FlowLayout.CENTER, 500, 100));
        JLabel emptyLabel = new JLabel("<html><b>Không tìm thấy sản phẩm nào.</b></html>");
        emptyLabel.setHorizontalAlignment(JLabel.CENTER);
        pnlProductList.add(emptyLabel);
    }
    
    pnlProductList.revalidate();
    pnlProductList.repaint();
    SwingUtilities.invokeLater(() -> jScrollPane5.getVerticalScrollBar().setValue(0));
}

// Sửa phương thức loadProductList() cũ (không tham số) để gọi phương thức mới
public void loadProductList() {
    try {
        List<SanPhamChiTietView> productList = sanPhamChiTietDAO.findAllDetailed();
        loadProductList(productList);
    } catch (Exception e) {
        // Xử lý lỗi tải dữ liệu ban đầu
        pnlProductList.removeAll();
        pnlProductList.setLayout(new FlowLayout(FlowLayout.CENTER, 500, 100));
        JLabel errorLabel = new JLabel("<html><font color='red'>LỖI KHI TẢI DỮ LIỆU SẢN PHẨM.</font><br>" + e.getMessage() + "</html>");
        errorLabel.setHorizontalAlignment(JLabel.CENTER);
        pnlProductList.add(errorLabel);
        pnlProductList.revalidate();
        pnlProductList.repaint();
    }
}
   // Trong class view.BanHang.java (Ví dụ: đặt cùng chỗ với fillCartTable())

// Trong class view.BanHang.java

public void fillPendingInvoicesTable() {
    // 1. Reset bảng Hóa đơn chờ (jTable5)
    pendingInvoicesModel.setRowCount(0); 

    try {
        // 🔥 FIX LỖI MOCK: Gọi phương thức đã được FIX trong Service
        // Phương thức này giờ đây gọi đến HoaDonDAO.findByTrangThai("Hóa đơn chờ")
        List<HoaDon> pendingList = hoaDonService.getAllPendingInvoices(); // Sử dụng hàm đã có 
        
        // Hoặc sử dụng findPendingInvoices nếu bạn đã sửa hàm đó trong HoaDonService
        // List<HoaDon> pendingList = hoaDonService.findPendingInvoices(); 
        
        // 2. Lặp qua danh sách Hóa đơn
        for (HoaDon hd : pendingList) {
            
            // Logic lấy tên khách hàng
            String tenKhachHang = "Khách lẻ"; 
            if (hd.getMaKhachHang() != null && !hd.getMaKhachHang().equals(MA_KHACH_LE)) {
                 // 💡 Lưu ý: Nếu muốn hiển thị tên KH thực tế, 
                 // bạn cần uncomment và implement dòng này bằng cách gọi KhachHangService
                 // tenKhachHang = khachHangService.findNameByMa(hd.getMaKhachHang());
            }
            
            // 3. Thêm hàng vào bảng
            pendingInvoicesModel.addRow(new Object[]{
                // Cột 1: Mã HĐ
                hd.getMaHoaDon(),
                
                // Cột 2: Tên Khách hàng
                tenKhachHang, 
                
                // Cột 3: Ngày lập
                hd.getNgayLap(), 
                
                // 🔥 Cột 4: Tổng tiền (Giá trị này giờ được lấy từ DB nhờ HoaDonService đã được sửa)
                // Cần đảm bảo giá trị này được format thành tiền tệ (tùy thuộc vào thiết lập cột)
                hd.getTongThanhToan(), 
                
                // Cột 5: Trạng thái
                hd.getTrangThaiThanhToan()
            });
        }
        
    } catch (Exception e) {
        System.err.println("Lỗi nghiêm trọng khi tải danh sách hóa đơn chờ từ DB: " + e.getMessage());
        e.printStackTrace();
    }
}


 public void fillCartTable() {
    cartTableModel.setRowCount(0); // Reset bảng Giỏ hàng (jTable6)
    BigDecimal tongTienHang = BigDecimal.ZERO; // Tổng tiền SAU giảm giá/chiết khấu

    if (currentHoaDon == null) {
        tongtien.setText("0");
        tongtiensauchietkhau.setText("0");
        return; 
    }
    
    // Lấy và Đổ dữ liệu Giỏ hàng (từ Mock List trong Service)
    List<GioHangViewModel> gioHangHienTai = banHangService.getGioHangList(currentHoaDon.getMaHoaDon());

    for (GioHangViewModel item : gioHangHienTai) {
        Vector<Object> row = new Vector<>();
        // Đổ dữ liệu các cột
        row.add(item.getMaSanPhamChiTiet());
        row.add(item.getTenSanPham());
        row.add(item.getTenKichCo());
        row.add(item.getTenMau()); 
        row.add(item.getSoLuongMua());
        row.add(item.getDonGiaBanLe()); 
        row.add(item.getThanhTien());
        
        cartTableModel.addRow(row);
        
        // Tính Tổng tiền hàng SAU giảm
        tongTienHang = tongTienHang.add(item.getThanhTien()); 
    }
    
    // 💡 BƯỚC QUAN TRỌNG: Cập nhật tổng tiền SAU GIẢM vào đối tượng HoaDon trong Mock List
    // (Cần đảm bảo BanHangService.updateInvoiceTotal() được cấu hình để lưu tongTienHang)
    banHangService.updateInvoiceTotal(currentHoaDon.getMaHoaDon()); 
    
    // Cập nhật các trường tổng tiền trên giao diện (Đồng nhất)
  tongtien.setText(formatCurrency(tongTienHang));
    tongtiensauchietkhau.setText(formatCurrency(tongTienHang));
    
    // 💥 GỌI LỆNH REFRESH BẢNG HÓA ĐƠN CHỜ
    fillPendingInvoicesTable(); 
}
    
    
    public void loadPendingInvoices() {
        pendingInvoicesModel.setRowCount(0); // jTable5
        
        // Giả định có phương thức lấy tất cả hóa đơn trạng thái "Chờ"
        List<HoaDon> pendingList = hoaDonService.getAllPendingInvoices(); 
        
        for (HoaDon hd : pendingList) {
            String tenKH = hd.getMaKhachHang().equals(MA_KHACH_LE) ? "Khách lẻ" : "Đã chọn KH"; 
            
            Vector<Object> row = new Vector<>();
            row.add(hd.getMaHoaDon());
            row.add(tenKH); 
            row.add(hd.getNgayLap());
            row.add(hd.getTongThanhToan());
            row.add(hd.getTrangThai());
            pendingInvoicesModel.addRow(row);
        }
    }

    private void fillInvoiceInfo() {
    if (currentHoaDon != null) {
        // 1. Cập nhật thông tin cơ bản
        MaHoaDon.setText(currentHoaDon.getMaHoaDon());
        ngayLap.setText(currentHoaDon.getNgayLap() != null ? currentHoaDon.getNgayLap().toString() : "Chưa có");
        
        // 2. Cập nhật thông tin Khách hàng
        if (currentKhachHang != null) {
            jTextField1.setText(currentKhachHang.getSoDienThoai());
            jTextField2.setText(currentKhachHang.getTenKhachHang());
            jTextField3.setText(String.valueOf(currentKhachHang.getDiemTichLuy())); 
        } else {
            // Trường hợp Khách lẻ
            jTextField1.setText("");
            jTextField2.setText("Khách lẻ");
            jTextField3.setText("0");
        }
        
        // 3. 🔥 FIX LỖI: Cập nhật GIẢM GIÁ TỔNG từ đối tượng HoaDon (đã được cache)
        
        // Lấy giá trị giảm giá từ đối tượng HoaDon
        BigDecimal giamGiaTuCache = currentHoaDon.getGiamGiaHoaDon() != null 
                                    ? currentHoaDon.getGiamGiaHoaDon() 
                                    : BigDecimal.ZERO;
        
        // Cập nhật biến trạng thái Form (rất quan trọng cho calculateDiscountedTotal())
        this.totalDiscountApplied = giamGiaTuCache;
        
        // Cập nhật trường hiển thị giảm giá
        GiaTriGiamGia.setText(formatCurrency(this.totalDiscountApplied));
        
        // 4. Kích hoạt tính toán lại tổng tiền cuối cùng
        calculateDiscountedTotal();
        
        enableInvoiceFields();
    } else {
        clearInvoiceFields();
        disableInvoiceFields();
    }
    
    // 5. Tải lại Giỏ hàng và Bảng Hóa đơn chờ
    fillCartTable();
    loadPendingInvoices();
}
    
   private void clearInvoiceFields() {
    MaHoaDon.setText("---");
    ngayLap.setText("---");
    tongtien.setText("0");
    tongtiensauchietkhau.setText("0");
    jTextField1.setText("");
    jTextField2.setText("Khách lẻ");
    jTextField3.setText("0");
    
    // 💡 SỬA ĐỔI: Chỉ gọi clearCart() nếu currentHoaDon tồn tại
    if (currentHoaDon != null) {
        banHangService.clearCart(currentHoaDon.getMaHoaDon());
        
        // Sau khi clear, Hóa đơn này có thể được coi là KHÔNG hoạt động nữa (hoặc bạn sẽ xóa nó)
        // Nếu bạn muốn giữ lại hóa đơn nhưng giỏ hàng trống, bạn giữ nguyên.
        // Nếu đây là hàm dọn dẹp sau khi thanh toán:
        // banHangService.removeInvoiceCartFromMap(currentHoaDon.getMaHoaDon());
        // currentHoaDon = null;
    }

    fillCartTable();
}
    
    private void disableInvoiceFields() {
        jButton7.setEnabled(false); // Thanh toán
        jButton8.setEnabled(false); // Hủy
        jButton9.setEnabled(false); // Xóa SP
        jButton12.setEnabled(false); // Giảm SL
        jButton3.setEnabled(false); // Xóa toàn bộ
        jTextField1.setEnabled(false); // SĐT
        GiaTriGiamGia.setEnabled(false); // Giảm giá
        jButton11.setEnabled(false); // Nhập mã giảm giá
    }
    
    private void enableInvoiceFields() {
        jButton7.setEnabled(true);
        jButton8.setEnabled(true); 
        jButton9.setEnabled(true);
        jButton12.setEnabled(true);
        jButton3.setEnabled(true);
        jTextField1.setEnabled(true);
        GiaTriGiamGia.setEnabled(true);
        jButton11.setEnabled(true);
    }
// Trong class BanHang.java

// 🔥 Lưu ý: Thay thế pnlDanhSachSanPham bằng tên biến chứa các ProductItemPanel thực tế của bạn
// Ví dụ: pnlProductDisplayArea, pnlSanPhamGrid, v.v.

public void addProductToCart(SanPhamChiTietView productToCart) {
    if (currentHoaDon == null) {
        JOptionPane.showMessageDialog(this, "Vui lòng tạo Hóa đơn mới hoặc chọn Hóa đơn chờ trước.", "Cảnh báo", JOptionPane.WARNING_MESSAGE);
        return;
    }
    
    // Kiểm tra tồn kho hiển thị (đã có)
    if (productToCart.getSoLuongTon() <= 0) {
        JOptionPane.showMessageDialog(this, "Sản phẩm này đã hết hàng.", "Cảnh báo", JOptionPane.WARNING_MESSAGE);
        return;
    }
    
    String maHoaDonHienTai = currentHoaDon.getMaHoaDon();
    
    try {
        // 1. Gọi Service: Thực hiện thêm vào giỏ hàng, trừ tồn kho DB và nhận về số lượng tồn mới
        // 🔥 Service phải ném Exception nếu tồn kho không đủ.
        int newSoLuongTon = banHangService.addProductToCart(maHoaDonHienTai, productToCart);
        
        // 2. TẢI LẠI BẢNG GIỎ HÀNG (để hiển thị sản phẩm vừa thêm/tăng số lượng)
        fillCartTable();
        
        // 3. CẬP NHẬT GIAO DIỆN SẢN PHẨM TRỰC TIẾP
        // Giả định pnlDanhSachSanPham là Container chứa các ProductItemPanel
        // Bạn cần thay thế tham chiếu này cho phù hợp với thiết kế của bạn.
        Container productContainer = pnlProductList; 
        
        for (Component component : productContainer.getComponents()) {
            if (component instanceof ho_tro.ProductItemPanel) {
                ho_tro.ProductItemPanel panel = (ho_tro.ProductItemPanel) component;
                
                // So sánh Mã SPCT để tìm panel chính xác vừa được click
                if (panel.getItemData().getMaSanPhamChiTiet().equals(productToCart.getMaSanPhamChiTiet())) {
                    // Gọi phương thức cập nhật UI đã tạo trong ProductItemPanel
                    panel.updateSoLuongTon(newSoLuongTon);
                    break; // Dừng vòng lặp sau khi cập nhật thành công
                }
            }
        }
        
    } catch (Exception e) {
        // Xử lý lỗi (Ví dụ: Lỗi tồn kho từ Service)
        JOptionPane.showMessageDialog(this, e.getMessage(), "Lỗi Thao Tác", JOptionPane.ERROR_MESSAGE);
        
        // Tải lại giỏ hàng (nếu lỗi xảy ra, Service đã thực hiện rollback giỏ hàng tạm thời)
        fillCartTable();
    }
}
    
// Trong class BanHang.java

public void setGiaTriGiamGia(String mucGiamGia) {
    // 1. Gán chuỗi giá trị giảm giá mới vào JTextField trên form Bán Hàng
    // Ví dụ: giatrigiamgia là tên JTextField
    GiaTriGiamGia.setText(mucGiamGia); 
    
    // 2. Gọi hàm tính toán để chuyển đổi % sang VND (nếu cần) và tính tổng cuối cùng
    calculateDiscountedTotal(); 
}

// Trong class view.BanHang.java

public void setRawDiscountRule(String mucGiamGia) {
    this.rawDiscountRule = mucGiamGia; // Lưu giá trị thô ("12%")
    calculateDiscountedTotal();        // Kích hoạt tính toán
}


public void setMaKhuyenMai(String maKM) {
    
    this.maKhuyenMaiApDung = maKM;
    System.out.println("Đã áp dụng mã khuyến mại: " + maKM);
}


private void resetForm() {
    // 1. Lưu trữ Mã HĐ vừa thanh toán/hủy để xóa khỏi bộ nhớ Map
    String maHDVuaGiaoDich = currentHoaDon != null ? currentHoaDon.getMaHoaDon() : "";
    
    // 2. Reset các biến global
    currentHoaDon = null;
    currentKhachHang = null;
    
    if (!maHDVuaGiaoDich.isEmpty()) {
          banHangService.removeInvoiceCartFromMap(maHDVuaGiaoDich);
    }
    
    // 3. Xóa các trường dữ liệu trên UI
    MaHoaDon.setText("---"); // Hoặc giá trị mặc định của bạn
    ngayLap.setText("---"); // Đặt lại ngày lập
    jTextField1.setText(""); // SĐT Khách hàng
    jTextField2.setText("Khách lẻ");
    jTextField3.setText("0"); // Điểm
    tongtien.setText("0.00");
    tongtiensauchietkhau.setText("0.00");
    jTextFieldTienKhachDua.setText("");
    jLabelTienThua.setText("0.00");

    // 4. Reset các trường giảm giá (RẤT QUAN TRỌNG)
    GiaTriGiamGia.setText("");
    this.rawDiscountRule = "";
    this.maKhuyenMaiApDung = null;
    
    // 5. Đóng/Tải lại các bảng và trạng thái
    fillCartTable(); // Hiển thị giỏ hàng trống
    fillPendingInvoicesTable(); // Cập nhật danh sách HĐ chờ
    disableInvoiceFields(); // Vô hiệu hóa các nút thao tác
    
    // 🔥 LOẠI BỎ logic TỰ ĐỘNG TẠO HÓA ĐƠN MỚI
    // Tức là bỏ toàn bộ khối try-catch sau đó.
}
// Trong view.BanHang.java

// Trong view.BanHang.java
 
private void processPayment() {
    // 1. Kiểm tra trạng thái cần thiết
    if (currentHoaDon == null) {
        JOptionPane.showMessageDialog(this, "Vui lòng chọn hoặc tạo hóa đơn mới trước khi thanh toán.", "Lỗi", JOptionPane.ERROR_MESSAGE);
        return;
    }
    
    String maHD = currentHoaDon.getMaHoaDon();
    
    List<GioHangViewModel> cartItems = banHangService.getGioHangList(maHD); 
    
    if (cartItems.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Giỏ hàng trống, không thể thanh toán.", "Lỗi", JOptionPane.ERROR_MESSAGE);
        return;
    }

    // Biến để theo dõi trạng thái thanh toán
    boolean paymentSuccess = false; 
    
    try {
        // 🔥 BỔ SUNG: CHẠY LẠI TÍNH TOÁN CUỐI CÙNG
        // Đảm bảo this.totalDiscountApplied được cập nhật với giá trị giảm giá mới nhất.
        calculateDiscountedTotal(); 
        
        // 2. Lấy thông tin thanh toán từ các trường trên Form
        String tongTienStr = tongtiensauchietkhau.getText().replace(",", "").replace(" VNĐ", "").trim();
        BigDecimal tongThanhToan = new BigDecimal(tongTienStr); 
        
        String tienKhachDuaStr = jTextFieldTienKhachDua.getText().replace(",", "").replace(" VNĐ", "").trim();
        BigDecimal tienKhachDua = tienKhachDuaStr.isEmpty() ? BigDecimal.ZERO : new BigDecimal(tienKhachDuaStr);

        String tienThuaStr = jLabelTienThua.getText().replace(",", "").replace(" VNĐ", "").trim();
        BigDecimal tienThua = tienThuaStr.isEmpty() ? BigDecimal.ZERO : new BigDecimal(tienThuaStr);
        
        // Lấy hình thức thanh toán
        String hinhThucThanhToan = (String) jComboBox5.getSelectedItem(); 
        
        
        // 🔥 BƯỚC 3: Xử lý theo hình thức thanh toán
        if ("Chuyển khoản".equals(hinhThucThanhToan)) {
            // 3a. Xử lý Thanh toán QR Code/Chuyển khoản
            
            View_QR_ThanhToan qrPanel = new View_QR_ThanhToan(tongThanhToan);
            
            Window parentWindow = SwingUtilities.getWindowAncestor(this);
            JDialog qrDialog = new JDialog((JFrame) parentWindow, "Thanh Toán QR Code", true); // true = Modal
            
            qrDialog.setContentPane(qrPanel);
            qrDialog.pack();
            qrDialog.setLocationRelativeTo(parentWindow);
            
            qrDialog.setVisible(true); 

            // Kiểm tra kết quả sau khi dialog đóng
            if (qrPanel.isPaymentConfirmed()) {
                paymentSuccess = true;
                JOptionPane.showMessageDialog(this, "Xác nhận đã nhận tiền chuyển khoản thành công.", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Thanh toán QR bị hủy hoặc chưa được xác nhận.", "Cảnh báo", JOptionPane.WARNING_MESSAGE);
                return; // Dừng tiến trình thanh toán
            }
            
        } else if ("Tiền mặt".equals(hinhThucThanhToan)) {
            // 3b. Xử lý Thanh toán Tiền mặt (Logic cũ)
            if (tienKhachDua.compareTo(tongThanhToan) < 0) {
                JOptionPane.showMessageDialog(this, "Tiền khách đưa không đủ.", "Cảnh báo", JOptionPane.WARNING_MESSAGE);
                return;
            }
            paymentSuccess = true;
            
        } else {
            // 3c. Các hình thức thanh toán khác (Mặc định là thành công)
            paymentSuccess = true;
        }

        // 🔥 BƯỚC 4: LƯU DỮ LIỆU VÀO DATABASE (Chỉ chạy khi paymentSuccess = true)
        if (paymentSuccess) {
            
            // Cập nhật đối tượng HoaDon với thông tin thanh toán
            currentHoaDon.setTongThanhToan(tongThanhToan);
            
            // 🔥 BỔ SUNG: GÁN GIÁ TRỊ GIẢM GIÁ ĐÃ TÍNH (GIẢI QUYẾT VẤN ĐỀ)
            currentHoaDon.setGiamGiaHoaDon(this.totalDiscountApplied);
            
            // --- LOGIC CẬP NHẬT TIỀN KHÁCH TRẢ & TIỀN THỪA ---
            if ("Chuyển khoản".equals(hinhThucThanhToan)) {
                // Với chuyển khoản, tiền khách trả = tổng tiền, tiền thừa = 0
                currentHoaDon.setTienKhachTra(tongThanhToan); 
                currentHoaDon.setTienThua(BigDecimal.ZERO); 
            } else {
                // Với Tiền mặt/Các hình thức khác: Sử dụng giá trị nhập liệu
                currentHoaDon.setTienKhachTra(tienKhachDua); 
                currentHoaDon.setTienThua(tienThua); 
            }
            // --- KẾT THÚC LOGIC CẬP NHẬT ---
            
            currentHoaDon.setHinhThucThanhToan(hinhThucThanhToan);
            currentHoaDon.setTrangThaiThanhToan("Đã thanh toán");

            // Gọi service để thực hiện thanh toán giao dịch (cập nhật HĐ, cập nhật SPCT)
            hoaDonService.completePayment(currentHoaDon, maHD); 

            JOptionPane.showMessageDialog(this, "Thanh toán hóa đơn " + maHD + " thành công!", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
            
            // 5. Reset giao diện sau khi thanh toán
            resetForm();
            fillPendingInvoicesTable(); 
        }
        
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "Vui lòng nhập số tiền hợp lệ.", "Lỗi", JOptionPane.ERROR_MESSAGE);
    } catch (Exception e) {
        // Xử lý lỗi DB, tồn kho...
        JOptionPane.showMessageDialog(this, "Lỗi khi xử lý thanh toán: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        e.printStackTrace();
    }
}

// Trong class BanHang.java



/**
 * Hàm tiện ích để định dạng BigDecimal thành chuỗi tiền tệ có dấu phân cách.
 */
public String formatCurrency(BigDecimal amount) {
    if (amount == null) {
        return "0.00";
    }

    // 1. Định nghĩa biểu tượng định dạng (sử dụng Locale.US hoặc custom)
    // Locale.US sử dụng dấu phẩy (,) làm phân cách hàng nghìn và dấu chấm (.) làm phân cách thập phân.
    DecimalFormatSymbols symbols = new DecimalFormatSymbols(Locale.US);
    
    // 2. Định nghĩa khuôn mẫu: #,##0.00
    // #: không hiển thị số 0 không cần thiết
    // 0: hiển thị số 0 cần thiết (để đảm bảo luôn có 2 số thập phân)
    DecimalFormat formatter = new DecimalFormat("#,##0.00", symbols);
    
    // Đảm bảo làm tròn về 2 chữ số (nếu BigDecimal có nhiều hơn 2 chữ số thập phân)
    // BigDecimal sẽ tự động làm tròn theo kiểu ROUND_HALF_EVEN (mặc định của DecimalFormat)
    
    return formatter.format(amount);
}

// Trong class view.BanHang.java

// Hàm tiện ích: Làm sạch và phân tích chuỗi số (cần thiết cho tổng tiền)
// Trong view.BanHang.java
// Trong class view.BanHang.java

private BigDecimal cleanAndParse(String text) {
    if (text == null || text.trim().isEmpty()) {
        return BigDecimal.ZERO;
    }
    try {
        // 🔥 CHỈ GIỮ LẠI SỐ VÀ DẤU CHẤM THẬP PHÂN
        String cleaned = text.replaceAll("[^\\d\\.]", ""); 
        
        if (cleaned.isEmpty()) return BigDecimal.ZERO;
        
        // Sử dụng setScale(0) để đảm bảo kết quả tính toán tiếp theo không có .0000
        return new BigDecimal(cleaned).setScale(4, RoundingMode.HALF_UP); // Giữ 4 chữ số thập phân nếu có (như 250000.0000)
    } catch (NumberFormatException e) {
        return BigDecimal.ZERO;
    }
}

// Trong class view.BanHang.java

// Trong class view.BanHang.java

// Trong class view.BanHang.java

public void calculateDiscountedTotal() {
    
    // 1. Kiểm tra trạng thái hóa đơn
    if (currentHoaDon == null) {
        // Không thể tính toán nếu không có hóa đơn đang hoạt động
        this.totalDiscountApplied = BigDecimal.ZERO;
        GiaTriGiamGia.setText("0 VNĐ");
        tongtiensauchietkhau.setText(tongtien.getText());
        return; 
    }
    
    // Lấy tổng tiền ban đầu (originalTotal)
    // Giả định cleanAndParse() là hàm chuyển đổi String (có VNĐ, dấu phẩy) sang BigDecimal
    BigDecimal originalTotal = cleanAndParse(tongtien.getText());
    
    // Lấy luật giảm giá thô
    String discountRule = this.rawDiscountRule; 
    BigDecimal totalDiscountAmount = BigDecimal.ZERO; 

    if (discountRule != null && !discountRule.isEmpty()) {
        
        // Loại bỏ ký tự không phải số/dấu chấm để phân tích (Ví dụ: "10%" -> "10")
        String cleanedDiscountValue = discountRule.replaceAll("[^\\d\\.]", "").trim();
        
        if (!cleanedDiscountValue.isEmpty()) {
            try {
                BigDecimal numericDiscountValue = new BigDecimal(cleanedDiscountValue);
                
                // Xử lý Giảm giá theo Phần trăm (%)
                if (discountRule.endsWith("%")) {
                    
                    BigDecimal percentage = numericDiscountValue.divide(new BigDecimal("100"), 4, RoundingMode.HALF_UP);
                    
                    // Tính số tiền giảm và LÀM TRÒN VỀ SỐ NGUYÊN (0 chữ số thập phân)
                    totalDiscountAmount = originalTotal.multiply(percentage)
                                                       .setScale(0, RoundingMode.HALF_UP);
                    
                } 
                // Xử lý Giảm giá theo Tiền mặt (VND)
                else {
                    
                    // Số tiền giảm là chính giá trị nhập vào, LÀM TRÒN VỀ SỐ NGUYÊN
                    totalDiscountAmount = numericDiscountValue.setScale(0, RoundingMode.HALF_UP);
                }
            
                // Đảm bảo số tiền giảm không vượt quá tổng tiền
                if (totalDiscountAmount.compareTo(originalTotal) > 0) {
                    totalDiscountAmount = originalTotal;
                }
                
            } catch (NumberFormatException e) {
                 // Giữ totalDiscountAmount = BigDecimal.ZERO nếu có lỗi phân tích số
                 System.err.println("Lỗi phân tích số giảm giá: " + e.getMessage());
            }
        }
    }
    
    // 🔥 2. LƯU GIÁ TRỊ GIẢM GIÁ VÀO BIẾN INSTANCE
    this.totalDiscountApplied = totalDiscountAmount;

    // 🔥 3. CẬP NHẬT GIẢM GIÁ VÀO SERVICE CACHE (QUAN TRỌNG ĐỂ LƯU DB SAU NÀY)
    // Phương thức này cần phải có trong BanHangService (hoặc HoaDonService)
    banHangService.updateInvoiceDiscountAmount(currentHoaDon.getMaHoaDon(), totalDiscountApplied); 
    
    // 4. Tính Tổng tiền sau chiết khấu
    BigDecimal discountedTotal = originalTotal.subtract(totalDiscountAmount);

    if (discountedTotal.compareTo(BigDecimal.ZERO) < 0) {
        discountedTotal = BigDecimal.ZERO;
    }
    
    // 5. Cập nhật giao diện
    GiaTriGiamGia.setText(formatCurrency(totalDiscountAmount));
    tongtiensauchietkhau.setText(formatCurrency(discountedTotal));
}
  // Trong class view.BanHang.java

/**
 * Cập nhật số lượng tồn kho của một sản phẩm cụ thể trên giao diện.
 * @param maSPCT Mã Sản phẩm Chi tiết cần cập nhật.
 * @param newSoLuongTon Số lượng tồn kho mới.
 */
public void updateProductItemQuantityUI(String maSPCT, int newSoLuongTon) {
    // Giả định pnlProductList là Container chứa các ProductItemPanel
    Container productContainer = pnlProductList; 
    
    // Lặp qua tất cả Component trong panel hiển thị sản phẩm
    for (Component component : productContainer.getComponents()) {
        if (component instanceof ho_tro.ProductItemPanel) {
            ho_tro.ProductItemPanel panel = (ho_tro.ProductItemPanel) component;
            
            // So sánh Mã SPCT để tìm panel chính xác
            if (panel.getItemData().getMaSanPhamChiTiet().equals(maSPCT)) {
                // Gọi phương thức cập nhật UI đã tạo trong ProductItemPanel
                panel.updateSoLuongTon(newSoLuongTon);
                break; // Dừng vòng lặp sau khi cập nhật thành công
            }
        }
    }
}


   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel7 = new javax.swing.JPanel();
        jScrollPane5 = new javax.swing.JScrollPane();
        pnlProductList = new javax.swing.JPanel();
        jPanel13 = new javax.swing.JPanel();
        jScrollPane6 = new javax.swing.JScrollPane();
        jTable5 = new javax.swing.JTable();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jTextField2 = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jTextField3 = new javax.swing.JTextField();
        jSeparator5 = new javax.swing.JSeparator();
        jLabel4 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel38 = new javax.swing.JLabel();
        jLabel39 = new javax.swing.JLabel();
        jLabel40 = new javax.swing.JLabel();
        GiaTriGiamGia = new javax.swing.JTextField();
        jComboBox5 = new javax.swing.JComboBox<>();
        jButton7 = new javax.swing.JButton();
        jButton11 = new javax.swing.JButton();
        jLabel41 = new javax.swing.JLabel();
        MaHoaDon = new javax.swing.JLabel();
        tenNhanVien = new javax.swing.JLabel();
        tongtien = new javax.swing.JLabel();
        ngayLap = new javax.swing.JLabel();
        tongtiensauchietkhau = new javax.swing.JLabel();
        jLabel42 = new javax.swing.JLabel();
        jLabel43 = new javax.swing.JLabel();
        jTextFieldTienKhachDua = new javax.swing.JTextField();
        jLabelTienThua = new javax.swing.JLabel();
        jButton8 = new javax.swing.JButton();
        jButton9 = new javax.swing.JButton();
        jButton12 = new javax.swing.JButton();
        jPanel14 = new javax.swing.JPanel();
        jScrollPane7 = new javax.swing.JScrollPane();
        jTable6 = new javax.swing.JTable();
        txtTimKiemSanPham = new javax.swing.JTextField();
        jButton1TimKiemSanPham = new javax.swing.JButton();

        setBackground(new java.awt.Color(255, 255, 255));
        setForeground(new java.awt.Color(255, 255, 255));

        jPanel7.setBackground(new java.awt.Color(255, 255, 255));
        jPanel7.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)), "Danh sách sản phẩm", javax.swing.border.TitledBorder.LEFT, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 12))); // NOI18N
        jPanel7.setLayout(new java.awt.BorderLayout());

        pnlProductList.setBackground(new java.awt.Color(255, 255, 255));
        pnlProductList.setLayout(new java.awt.GridLayout(1, 0));
        jScrollPane5.setViewportView(pnlProductList);

        jPanel7.add(jScrollPane5, java.awt.BorderLayout.CENTER);

        jPanel13.setBackground(new java.awt.Color(255, 255, 255));
        jPanel13.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)), "Hóa đơn ", javax.swing.border.TitledBorder.LEFT, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 12))); // NOI18N

        jTable5.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "Mã hóa đơn", "Tên khách hàng", "Số điện thoại", "ngày lập", "tổng tiền sau chiết khấu", "trạng thái"
            }
        ));
        jTable5.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable5MouseClicked(evt);
            }
        });
        jScrollPane6.setViewportView(jTable5);

        javax.swing.GroupLayout jPanel13Layout = new javax.swing.GroupLayout(jPanel13);
        jPanel13.setLayout(jPanel13Layout);
        jPanel13Layout.setHorizontalGroup(
            jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel13Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jScrollPane6, javax.swing.GroupLayout.PREFERRED_SIZE, 876, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(32, 32, 32))
        );
        jPanel13Layout.setVerticalGroup(
            jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel13Layout.createSequentialGroup()
                .addComponent(jScrollPane6, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 4, Short.MAX_VALUE))
        );

        jButton2.setBackground(new java.awt.Color(255, 153, 0));
        jButton2.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jButton2.setForeground(new java.awt.Color(255, 255, 255));
        jButton2.setText("Tạo Hóa đơn");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        jButton3.setBackground(new java.awt.Color(255, 153, 0));
        jButton3.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton3.setForeground(new java.awt.Color(255, 255, 255));
        jButton3.setText("Xóa toàn bộ");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)), "Hóa đơn\n", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 12))); // NOI18N
        jPanel1.setForeground(new java.awt.Color(255, 255, 255));

        jLabel1.setText("Số điện thoại:");

        jTextField1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField1ActionPerformed(evt);
            }
        });
        jTextField1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                jTextField1KeyReleased(evt);
            }
        });

        jLabel2.setText("Tên khách hàng:");

        jTextField2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField2ActionPerformed(evt);
            }
        });

        jLabel3.setText("Điểm tích lũy:");

        jTextField3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField3ActionPerformed(evt);
            }
        });

        jSeparator5.setBackground(new java.awt.Color(0, 0, 0));
        jSeparator5.setForeground(new java.awt.Color(0, 0, 0));

        jLabel4.setText("Mã hóa đơn:");

        jLabel6.setText("Tên nhân viên:");

        jLabel7.setText("Ngày lập:");

        jLabel38.setText("Tổng tiền:");

        jLabel39.setText("Khuyến mại:");

        jLabel40.setText("Hình thức thanh toán:");

        GiaTriGiamGia.setForeground(new java.awt.Color(255, 51, 0));
        GiaTriGiamGia.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                GiaTriGiamGiaActionPerformed(evt);
            }
        });

        jComboBox5.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Chuyển khoản", "Tiền mặt" }));
        jComboBox5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBox5ActionPerformed(evt);
            }
        });

        jButton7.setBackground(new java.awt.Color(255, 153, 0));
        jButton7.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jButton7.setForeground(new java.awt.Color(255, 255, 255));
        jButton7.setText("Thanh toán");

        jButton11.setBackground(new java.awt.Color(255, 153, 0));
        jButton11.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton11.setForeground(new java.awt.Color(255, 255, 255));
        jButton11.setText("Nhập mã giảm giá");
        jButton11.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton11ActionPerformed(evt);
            }
        });

        jLabel41.setText("tổng tiền sau giảm giá:");

        tongtien.setForeground(new java.awt.Color(0, 153, 51));

        tongtiensauchietkhau.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        tongtiensauchietkhau.setForeground(new java.awt.Color(0, 153, 51));

        jLabel42.setText("Tiền khách đưa:");

        jLabel43.setText("Tiền thừa:");

        jLabelTienThua.setForeground(new java.awt.Color(255, 51, 0));

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jButton7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addComponent(jSeparator5))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel39)
                                    .addComponent(jLabel41)
                                    .addComponent(jLabel4)
                                    .addComponent(jLabel6)
                                    .addComponent(jLabel7)
                                    .addComponent(jLabel38))
                                .addGap(12, 12, 12)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(GiaTriGiamGia, javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(jButton11, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(tongtiensauchietkhau, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(MaHoaDon, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(ngayLap, javax.swing.GroupLayout.PREFERRED_SIZE, 164, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(tongtien, javax.swing.GroupLayout.PREFERRED_SIZE, 164, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(tenNhanVien, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGap(0, 8, Short.MAX_VALUE))))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel40)
                                            .addComponent(jLabel42)
                                            .addComponent(jLabel43))
                                        .addGap(18, 18, 18)
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addComponent(jComboBox5, 0, 170, Short.MAX_VALUE)
                                            .addComponent(jTextFieldTienKhachDua)
                                            .addComponent(jLabelTienThua, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel2)
                                            .addComponent(jLabel1))
                                        .addGap(48, 48, 48)
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(jTextField3, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE))))
                                .addGap(0, 0, Short.MAX_VALUE)))
                        .addContainerGap())
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel3)
                        .addGap(15, 246, Short.MAX_VALUE))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(jTextField3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jSeparator5, javax.swing.GroupLayout.PREFERRED_SIZE, 9, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel4)
                    .addComponent(MaHoaDon, javax.swing.GroupLayout.DEFAULT_SIZE, 22, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel6)
                    .addComponent(tenNhanVien, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel7)
                        .addGap(18, 18, 18))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(ngayLap, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel38)
                    .addComponent(tongtien, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel39)
                    .addComponent(GiaTriGiamGia, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton11, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 78, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel41)
                    .addComponent(tongtiensauchietkhau, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(26, 26, 26)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel40)
                    .addComponent(jComboBox5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel42)
                    .addComponent(jTextFieldTienKhachDua, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel43)
                        .addGap(15, 15, 15)
                        .addComponent(jButton7, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabelTienThua, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)))
        );

        jButton8.setBackground(new java.awt.Color(255, 153, 0));
        jButton8.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jButton8.setForeground(new java.awt.Color(255, 255, 255));
        jButton8.setText("Hủy");
        jButton8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton8ActionPerformed(evt);
            }
        });

        jButton9.setBackground(new java.awt.Color(255, 153, 0));
        jButton9.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton9.setForeground(new java.awt.Color(255, 255, 255));
        jButton9.setText("Xóa sản phẩm");
        jButton9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton9ActionPerformed(evt);
            }
        });

        jButton12.setBackground(new java.awt.Color(255, 153, 0));
        jButton12.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton12.setForeground(new java.awt.Color(255, 255, 255));
        jButton12.setText("Giảm số lượng");
        jButton12.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton12ActionPerformed(evt);
            }
        });

        jPanel14.setBackground(new java.awt.Color(255, 255, 255));
        jPanel14.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)), "Giỏ hàng\n", javax.swing.border.TitledBorder.LEFT, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 12))); // NOI18N

        jTable6.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "Mã Biến thể", "Tên sản phẩm", "Kích cỡ", "Màu sắc", "Số lượng", "Mã vạch", "Giá bán lẻ"
            }
        ));
        jScrollPane7.setViewportView(jTable6);
        if (jTable6.getColumnModel().getColumnCount() > 0) {
            jTable6.getColumnModel().getColumn(6).setHeaderValue("");
        }

        javax.swing.GroupLayout jPanel14Layout = new javax.swing.GroupLayout(jPanel14);
        jPanel14.setLayout(jPanel14Layout);
        jPanel14Layout.setHorizontalGroup(
            jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel14Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jScrollPane7, javax.swing.GroupLayout.PREFERRED_SIZE, 882, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(26, 26, 26))
        );
        jPanel14Layout.setVerticalGroup(
            jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel14Layout.createSequentialGroup()
                .addComponent(jScrollPane7, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 10, Short.MAX_VALUE))
        );

        txtTimKiemSanPham.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtTimKiemSanPhamActionPerformed(evt);
            }
        });

        jButton1TimKiemSanPham.setBackground(new java.awt.Color(255, 153, 0));
        jButton1TimKiemSanPham.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton1TimKiemSanPham.setForeground(new java.awt.Color(255, 255, 255));
        jButton1TimKiemSanPham.setText("Tìm kiếm");
        jButton1TimKiemSanPham.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1TimKiemSanPhamActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(jButton12)
                        .addGap(28, 28, 28)
                        .addComponent(jButton9)
                        .addGap(18, 18, 18)
                        .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jPanel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(layout.createSequentialGroup()
                                .addContainerGap()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(txtTimKiemSanPham, javax.swing.GroupLayout.PREFERRED_SIZE, 201, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jButton1TimKiemSanPham))
                                    .addComponent(jPanel13, javax.swing.GroupLayout.PREFERRED_SIZE, 895, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(jPanel14, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(jButton2)
                        .addGap(59, 59, 59)
                        .addComponent(jButton8, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jButton8, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addContainerGap())
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jPanel13, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jPanel14, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jButton12, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jButton9, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jButton3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(jButton1TimKiemSanPham, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(txtTimKiemSanPham, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jPanel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );

        jPanel13.getAccessibleContext().setAccessibleName("Giỏ hàng");
    }// </editor-fold>//GEN-END:initComponents

    private void GiaTriGiamGiaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_GiaTriGiamGiaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_GiaTriGiamGiaActionPerformed

    private void jTextField3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField3ActionPerformed

    private void jTextField2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField2ActionPerformed

    private void jTextField1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
try {
    // Lấy mã nhân viên thực tế đang đăng nhập
    String maNhanVienThuc = MA_KHACH_LE; // Giá trị mặc định là khách lẻ/sai
    
    // Sử dụng util.Auth để lấy thông tin người dùng
    if (ho_tro.XacThuc.isLoggedIn()) {
        maNhanVienThuc = ho_tro.XacThuc.user().getMaNhanVien();
    } else {
        // Trường hợp khẩn cấp: Nếu chưa đăng nhập, không cho tạo HĐ
        JOptionPane.showMessageDialog(this, "Bạn cần đăng nhập để tạo hóa đơn.", "Lỗi phiên làm việc", JOptionPane.ERROR_MESSAGE);
        return;
    }

    // 🔥 BƯỚC 1: KIỂM TRA GIỚI HẠN HÓA ĐƠN CHỜ
    int currentPendingCount = hoaDonService.countPendingInvoices();
    
    if (currentPendingCount >= MAX_PENDING_INVOICES) {
        JOptionPane.showMessageDialog(this,
            "Đã đạt giới hạn tối đa " + MAX_PENDING_INVOICES + " hóa đơn chờ. Vui lòng thanh toán hoặc hủy hóa đơn hiện có.",
            "Giới hạn hóa đơn chờ",
            JOptionPane.WARNING_MESSAGE);
        return; // Dừng việc tạo hóa đơn mới
    }
    
    // 2. Kiểm tra nếu có HĐ đang hoạt động, HỎI XÁC NHẬN
    // 💡 SỬA ĐỔI: Phải kiểm tra giỏ hàng của Hóa đơn đang hoạt động
    if (currentHoaDon != null && !banHangService.isCartEmpty(currentHoaDon.getMaHoaDon())) { 
        int confirm = JOptionPane.showConfirmDialog(this,
            "Hóa đơn " + currentHoaDon.getMaHoaDon() + " đang có sản phẩm. Bạn muốn tạo hóa đơn mới không?",
            "Xác nhận", JOptionPane.YES_NO_OPTION);
        
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }
    }
    
    // 3. Tạo Hóa đơn mới (Lưu tạm vào DB)
    // ✅ ĐÃ SỬ DỤNG maNhanVienThuc THAY CHO MA_NHAN_VIEN_TEST
    HoaDon newHd = hoaDonService.createHoaDonMoi(maNhanVienThuc, MA_KHACH_LE);
    
    // 4. Cập nhật trạng thái
    currentHoaDon = newHd; // Thiết lập HĐ mới là HĐ đang hoạt động
    currentKhachHang = null;
    // 💡 BỎ: Không cần gọi banHangService.clearCart() vì giỏ hàng HĐ mới chưa có trong Map
    
    // 5. Cập nhật giao diện
    fillInvoiceInfo(); // fillInvoiceInfo() gọi fillCartTable() (sẽ hiển thị giỏ hàng trống cho HĐ mới)
    loadPendingInvoices();
    
    JOptionPane.showMessageDialog(this, "Đã tạo Hóa đơn chờ mới: " + newHd.getMaHoaDon(), "Thông báo", JOptionPane.INFORMATION_MESSAGE);
    
} catch (Exception e) {
    JOptionPane.showMessageDialog(this, "Lỗi khi tạo hóa đơn: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
    e.printStackTrace();
}
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton9ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton9ActionPerformed
int selectedRow = jTable6.getSelectedRow();
    
    if (currentHoaDon == null || selectedRow < 0) {
        JOptionPane.showMessageDialog(this, "Vui lòng chọn sản phẩm trong Giỏ hàng để xóa.", "Cảnh báo", JOptionPane.WARNING_MESSAGE);
        return;
    }
    
    // 1. Lấy Mã SPCT trước khi xóa
    String maSPCT = (String) jTable6.getValueAt(selectedRow, 0); 
    
    // 2. Gọi Service để xóa (Service đã tự hoàn kho trong DB)
    banHangService.removeProduct(currentHoaDon.getMaHoaDon(), selectedRow);
    
    // 3. TẢI LẠI GIỎ HÀNG VÀ CẬP NHẬT TỒN KHO UI (Bổ sung)
    fillCartTable();
    
    // 4. Lấy tồn kho MỚI nhất từ DB (vì service đã cập nhật DB)
    int newTonKho = sanPhamChiTietDAO.getSoLuongTonByMa(maSPCT);
    
    // 🔥 5. CẬP NHẬT UI TỒN KHO TRỰC TIẾP
    updateProductItemQuantityUI(maSPCT, newTonKho);
    }//GEN-LAST:event_jButton9ActionPerformed

    private void jButton12ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton12ActionPerformed
int selectedRow = jTable6.getSelectedRow();
    
    if (currentHoaDon == null || selectedRow < 0) {
        JOptionPane.showMessageDialog(this, "Vui lòng chọn sản phẩm trong Giỏ hàng để giảm số lượng.", "Cảnh báo", JOptionPane.WARNING_MESSAGE);
        return;
    }
    
    // 1. Lấy Mã SPCT và số lượng cũ trước khi thao tác
    String maSPCT = (String) jTable6.getValueAt(selectedRow, 0); // Cột Mã Biến thể
    
    // 2. Gọi Service để giảm số lượng (Service đã tự tăng tồn kho trong DB)
    banHangService.decreaseQuantity(currentHoaDon.getMaHoaDon(), selectedRow);
    
    // 3. TẢI LẠI GIỎ HÀNG VÀ CẬP NHẬT TỒN KHO UI (Bổ sung)
    fillCartTable();
    
    // 4. Lấy tồn kho MỚI nhất từ DB (vì service đã cập nhật DB)
    int newTonKho = sanPhamChiTietDAO.getSoLuongTonByMa(maSPCT);
    
    // 🔥 5. CẬP NHẬT UI TỒN KHO TRỰC TIẾP
    updateProductItemQuantityUI(maSPCT, newTonKho);    
    }//GEN-LAST:event_jButton12ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
if (currentHoaDon == null || banHangService.isCartEmpty(currentHoaDon.getMaHoaDon())) {
        JOptionPane.showMessageDialog(this, "Giỏ hàng đã trống.", "Cảnh báo", JOptionPane.WARNING_MESSAGE);
        return;
    }
    
    int confirm = JOptionPane.showConfirmDialog(this,
        "Xác nhận xóa toàn bộ sản phẩm khỏi Giỏ hàng của HĐ " + currentHoaDon.getMaHoaDon() + "?",
        "Xác nhận", JOptionPane.YES_NO_OPTION);
    
   if (confirm == JOptionPane.YES_OPTION) {
        
        // 1. Lấy danh sách Mã SPCT và số lượng cũ trước khi xóa/clear
        List<GioHangViewModel> itemsToClear = banHangService.getGioHangList(currentHoaDon.getMaHoaDon());
        
        // 2. Gọi Service để xóa toàn bộ giỏ hàng
        // 🔥 QUAN TRỌNG: Phương thức này phải đảm bảo Hoàn kho DB 
        //    (hoặc không hoàn kho nếu tồn kho chưa bị trừ DB) và xóa khỏi Map.
        //    Giả định: Service đã xử lý hoàn kho (nếu cần) và xóa khỏi Map.
        banHangService.clearCart(currentHoaDon.getMaHoaDon()); 
        
        // 3. TẢI LẠI GIỎ HÀNG: Làm trống bảng giỏ hàng UI
        fillCartTable();
        
        // 4. LẶP VÀ CẬP NHẬT UI TỒN KHO TRỰC TIẾP CHO TỪNG SẢN PHẨM
        for(GioHangViewModel item : itemsToClear) {
            String maSPCT = item.getMaSanPhamChiTiet();
            
            // 5. Lấy tồn kho MỚI nhất từ DB sau khi Hoàn kho đã xảy ra
            int newTonKho;
            try {
                 // Dùng SanPhamChiTietDAO đã được khai báo/inject
                 newTonKho = sanPhamChiTietDAO.getSoLuongTonByMa(maSPCT);
            } catch (Exception e) {
                 // Xử lý lỗi nếu không lấy được tồn kho
                 System.err.println("Lỗi khi lấy tồn kho cho SPCT: " + maSPCT);
                 newTonKho = -1; // Đặt giá trị mặc định để tránh lỗi
            }
            
            // 🔥 6. CẬP NHẬT UI TỒN KHO TRỰC TIẾP
            updateProductItemQuantityUI(maSPCT, newTonKho);
        }
        
        // 7. Cập nhật lại tổng tiền/giảm giá trên UI (vì giỏ hàng đã trống)
        fillInvoiceInfo(); 
        loadProductList(); 

        JOptionPane.showMessageDialog(this, "Đã xóa toàn bộ sản phẩm khỏi Giỏ hàng.", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
    }
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jTextField1KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField1KeyReleased
    
   // 🔥 Cần đảm bảo các biến sau đã được khai báo ở cấp class:
    // private HoaDon currentHoaDon;
    // private KhachHang currentKhachHang;
    // private KhachHangService khachHangService;
    // private HoaDonService hoaDonService;
    // private final String MA_KHACH_LE = "..."; 
    
    if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
        if (currentHoaDon == null) {
            JOptionPane.showMessageDialog(this, "Vui lòng tạo Hóa đơn mới trước khi tìm kiếm khách hàng.", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        String soDienThoai = jTextField1.getText().trim(); 
        
        // Giả định bạn chỉ muốn xử lý khi SĐT có độ dài hợp lệ
        if (soDienThoai.length() >= 9) {
            // 1. Tìm kiếm hoặc hỏi thêm mới Khách hàng
            // (Logic xử lý hiển thị dialog thêm mới nằm trong KhachHangService.handleKhachHangSearch)
            KhachHang kh = khachHangService.handleKhachHangSearch(soDienThoai, this);
            
            if (kh != null) {
                // Đã tìm thấy hoặc vừa thêm mới KH thành công
                currentKhachHang = kh;
                
                // Cập nhật thông tin KH trên giao diện
                jTextField2.setText(kh.getTenKhachHang());
                // Chuyển Integer sang String
                jTextField3.setText(String.valueOf(kh.getDiemTichLuy() != null ? kh.getDiemTichLuy() : 0)); 
                
                // Cập nhật MaKH vào Hóa đơn hiện tại
                try {
                    // ✅ Đã bọc trong try-catch để xử lý ngoại lệ (unreported exception)
                    hoaDonService.updateKhachHangForInvoice(currentHoaDon.getMaHoaDon(), kh.getMaKhachHang());
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(this, "Lỗi cập nhật Khách hàng cho Hóa đơn: " + e.getMessage(), "Lỗi DB", JOptionPane.ERROR_MESSAGE);
                    e.printStackTrace();
                }
            } else {
                // Nếu KH không tìm thấy VÀ người dùng chọn KHÔNG thêm mới (Service trả về null)
                currentKhachHang = null;
                jTextField2.setText("Khách lẻ");
                jTextField3.setText("0");
                
                // Đảm bảo Hóa đơn quay về Khách lẻ
                try {
                    // ✅ Đã bọc trong try-catch để xử lý ngoại lệ (unreported exception)
                    // Giả định MA_KHACH_LE là Mã KH mặc định cho Khách lẻ (ví dụ: "KL000")
                    hoaDonService.updateKhachHangForInvoice(currentHoaDon.getMaHoaDon(), MA_KHACH_LE);
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(this, "Lỗi đưa Hóa đơn về Khách lẻ: " + e.getMessage(), "Lỗi DB", JOptionPane.ERROR_MESSAGE);
                    e.printStackTrace();
                }
            }
        }
    }

    }//GEN-LAST:event_jTextField1KeyReleased

    private void jTable5MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable5MouseClicked
   // Lấy dòng được chọn từ JTable5 (Danh sách Hóa đơn chờ)
    int row = jTable5.getSelectedRow();
    
    if (row >= 0) {
        
        // Lấy Mã Hóa đơn từ cột đầu tiên (index 0) của dòng được chọn
        String maHD = (String) pendingInvoicesModel.getValueAt(row, 0); 
        
        try {
            // 1. Load Hóa đơn từ DB
            HoaDon selectedHd = hoaDonService.findByMaHD(maHD); 
            
            // 2. 🔥 SỬ DỤNG PHƯƠNG THỨC MỚI: Tải từ DB hoặc Map vào bộ nhớ tạm
            // Phương thức này tự động lưu giỏ hàng của HĐ này vào Map và trả về nó.
            banHangService.loadAndSetActiveCart(maHD); 
            
            // 3. Cập nhật trạng thái và biến global
            currentHoaDon = selectedHd;
            
            // Tải thông tin Khách hàng
            if (selectedHd.getMaKhachHang() != null && !selectedHd.getMaKhachHang().equals(MA_KHACH_LE)) {
                currentKhachHang = khachHangService.findByMaKH(selectedHd.getMaKhachHang());
            } else {
                currentKhachHang = null;
            }
            
            // 4. Cập nhật giao diện
            fillInvoiceInfo(); // Cập nhật thông tin chung và gọi fillCartTable()
            
        } catch (Exception e) {
            System.err.println("Lỗi khi tải hóa đơn chờ: " + e.getMessage());
            e.printStackTrace(); 
            JOptionPane.showMessageDialog(this, "Lỗi khi tải hóa đơn chờ: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }
    }//GEN-LAST:event_jTable5MouseClicked

    private void jButton11ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton11ActionPerformed
      Window parentWindow = SwingUtilities.getWindowAncestor(this);

    // 1. Tạo JDialog
    JDialog dialog = new JDialog((JFrame) parentWindow, "Áp dụng Mã Giảm Giá", true);

    // 🔥🔥 SỬA LỖI TẠI ĐÂY: Dùng Constructor 2 tham số
    // (Tham chiếu đến chính form Bán Hàng hiện tại và JDialog)
    NhapMaGiamGia giamGiaPanel = new NhapMaGiamGia((BanHang) this, dialog);

    // 2. Thiết lập nội dung và hiển thị
    dialog.setContentPane(giamGiaPanel);
    dialog.pack();
    dialog.setLocationRelativeTo(parentWindow);
    dialog.setVisible(true);
    }//GEN-LAST:event_jButton11ActionPerformed

    private void jButton1TimKiemSanPhamActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1TimKiemSanPhamActionPerformed
   // 1. Lấy từ khóa tìm kiếm
    String keyword = txtTimKiemSanPham.getText().trim();
    
    // Kiểm tra placeholder (nếu có)
    if (keyword.isEmpty() || keyword.equals("Tìm kiếm tên, màu sắc, kích cỡ, công dụng...")) {
        // Nếu trống, tải lại toàn bộ danh sách
        loadProductList();
        return;
    }
    
    try {
        // 2. Gọi DAO để tìm kiếm đa trường
        // Phương thức này đã được thống nhất là searchProducts()
        List<SanPhamChiTietView> resultList = sanPhamChiTietDAO.searchProducts(keyword);
        
        // 3. Đổ dữ liệu kết quả tìm kiếm vào pnlProductList
        loadProductList(resultList);
        
    } catch (Exception e) {
        MsgBox.alert(this, "Lỗi khi tìm kiếm sản phẩm: " + e.getMessage());
        e.printStackTrace();
    }
    
    }//GEN-LAST:event_jButton1TimKiemSanPhamActionPerformed

    private void jComboBox5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBox5ActionPerformed
     // 1. Lấy giá trị được chọn
    String selectedPaymentMethod = (String) jComboBox5.getSelectedItem();

    // 2. Kiểm tra và cập nhật hiển thị theo yêu cầu mới
    if ("Tiền mặt".equals(selectedPaymentMethod)) {
        // Yêu cầu: Nếu chọn Tiền mặt, HIỂN THỊ các ô nhập/hiển thị tiền khách đưa và tiền thừa
        
        // HIỂN THỊ TextField nhập Tiền khách đưa
        jTextFieldTienKhachDua.setVisible(true); 
        
        // HIỂN THỊ Label hiển thị Tiền thừa
        jLabelTienThua.setVisible(true); 
        
        // HIỂN THỊ các Label khác (có thể là nhãn "Tiền khách đưa", "Tiền thừa")
        jLabel42.setVisible(true);            
        jLabel43.setVisible(true);            
        
        // Đảm bảo không còn giá trị cũ nếu đã bị ẩn trước đó (tùy chọn)
        // jTextFieldTienKhachDua.setText(""); 
        // jLabelTienThua.setText(""); 

    } else {
        // Nếu chọn hình thức khác (Chuyển khoản, v.v.), ẨN các ô này
        
        // ẨN TextField
        jTextFieldTienKhachDua.setVisible(false); 
        
        // ẨN Label
        jLabelTienThua.setVisible(false);      
        
        // ẨN các Label khác
        jLabel42.setVisible(false);            
        jLabel43.setVisible(false);            
        
        // Xóa giá trị khi ẩn (thường nên làm để tránh nhầm lẫn)
        jTextFieldTienKhachDua.setText(""); 
        jLabelTienThua.setText("");
    }
    
    // 3. Yêu cầu cập nhật bố cục
    // Đây là bước RẤT QUAN TRỌNG để Swing vẽ lại giao diện sau khi thay đổi Visible
    if (jPanel1 != null) {
        jPanel1.revalidate();
        jPanel1.repaint();
    }
    }//GEN-LAST:event_jComboBox5ActionPerformed

    private void jButton8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton8ActionPerformed
    // 1. Kiểm tra Hóa đơn đang chọn (Giữ nguyên)
    if (currentHoaDon == null) {
        JOptionPane.showMessageDialog(this, "Vui lòng chọn Hóa đơn chờ cần hủy.", "Cảnh báo", JOptionPane.WARNING_MESSAGE);
        return;
    }
    
    // 2. Yêu cầu xác nhận (Giữ nguyên)
    int confirm = JOptionPane.showConfirmDialog(this,
            "Bạn có chắc chắn muốn hủy Hóa đơn " + currentHoaDon.getMaHoaDon() + " không? Hành động này không thể hoàn tác.",
            "Xác nhận Hủy Hóa đơn",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE);
    
    if (confirm != JOptionPane.YES_OPTION) {
        return; // Người dùng chọn KHÔNG hủy
    }
    
    String maHDCanHuy = currentHoaDon.getMaHoaDon();
    
    try {
        // --- 1. XỬ LÝ BUSINESS LOGIC (Service) ---
        
        // 🔥 Gọi Service, bao gồm:
        //    a) Lấy chi tiết hóa đơn (CTHD)
        //    b) Hoàn lại TỒN KHO cho từng sản phẩm trong CTHD (Sử dụng updateSoLuongTonForRefund)
        //    c) Xóa CTHD và Hóa đơn chính trong DB (Transaction)
        //    d) Xóa giỏ hàng khỏi Map Cache trong BanHangService (banHangService.removeInvoiceCartFromMap)
        hoaDonService.deleteHoaDon(maHDCanHuy);
        
        // --- 2. CẬP NHẬT TRẠNG THÁI VÀ GIAO DIỆN (UI) ---

        // 2a. Reset trạng thái Hóa đơn hiện tại
        currentHoaDon = null;
        currentKhachHang = null;
        
        // 2b. Làm mới giao diện Hóa đơn và Khách hàng
        fillInvoiceInfo(); // Xóa thông tin HD và KH trên các trường nhập liệu
        
        // 2c. 🔥 CẬP NHẬT GIỎ HÀNG: Xóa/làm trống bảng giỏ hàng UI
        // Đây là điều bạn yêu cầu: cập nhật lại giỏ hàng (làm trống)
        fillCartTable(); // Phương thức này sẽ tải giỏ hàng của currentHoaDon (hiện là null hoặc rỗng)
                         // Nếu giỏ hàng hiện tại (currentHoaDon) đã là null, nó sẽ hiển thị giỏ hàng trống.
        
        // 2d. Tải lại danh sách Hóa đơn chờ (Đã mất HD vừa hủy)
        loadPendingInvoices(); 
        
        // 2e. 🔥 CẬP NHẬT UI TỒN KHO TRỰC TIẾP
        // Vì toàn bộ logic hoàn kho đã xảy ra trong DB, chúng ta cần cập nhật lại BẢNG SẢN PHẨM.
        // Cần gọi phương thức tải lại toàn bộ bảng sản phẩm để hiển thị tồn kho mới (45).
        loadProductList(); // Giả định đây là phương thức tải lại toàn bộ sản phẩm trên UI
        
        JOptionPane.showMessageDialog(this,
            "Đã hủy thành công Hóa đơn: " + maHDCanHuy + ". Tồn kho đã được hoàn lại và giỏ hàng đã trống.",
            "Thông báo",
            JOptionPane.INFORMATION_MESSAGE);
        
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this,
            "Lỗi khi hủy hóa đơn: " + e.getMessage(),
            "Lỗi",
            JOptionPane.ERROR_MESSAGE);
        e.printStackTrace();
    }
    }//GEN-LAST:event_jButton8ActionPerformed

    private void txtTimKiemSanPhamActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTimKiemSanPhamActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtTimKiemSanPhamActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField GiaTriGiamGia;
    private javax.swing.JLabel MaHoaDon;
    private javax.swing.JButton jButton11;
    private javax.swing.JButton jButton12;
    private javax.swing.JButton jButton1TimKiemSanPham;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton7;
    private javax.swing.JButton jButton8;
    private javax.swing.JButton jButton9;
    private javax.swing.JComboBox<String> jComboBox5;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel38;
    private javax.swing.JLabel jLabel39;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel40;
    private javax.swing.JLabel jLabel41;
    private javax.swing.JLabel jLabel42;
    private javax.swing.JLabel jLabel43;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabelTienThua;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel13;
    private javax.swing.JPanel jPanel14;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JScrollPane jScrollPane6;
    private javax.swing.JScrollPane jScrollPane7;
    private javax.swing.JSeparator jSeparator5;
    private javax.swing.JTable jTable5;
    private javax.swing.JTable jTable6;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTextField jTextField3;
    private javax.swing.JTextField jTextFieldTienKhachDua;
    private javax.swing.JLabel ngayLap;
    private javax.swing.JPanel pnlProductList;
    private javax.swing.JLabel tenNhanVien;
    private javax.swing.JLabel tongtien;
    private javax.swing.JLabel tongtiensauchietkhau;
    private javax.swing.JTextField txtTimKiemSanPham;
    // End of variables declaration//GEN-END:variables
}
