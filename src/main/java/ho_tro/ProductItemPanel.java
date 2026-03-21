package ho_tro;

import entity.SanPhamChiTietView; 
import view.BanHang; 
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File; 
import java.text.NumberFormat;
import java.util.Locale;
import java.math.BigDecimal; 

public class ProductItemPanel extends JPanel {

    private SanPhamChiTietView itemData; 
    private BanHang parentView; 

    private JLabel lblHinhAnh;
    private JLabel lblTenSP;
    private JLabel lblMaSPCT; // THÊM: Mã sản phẩm chi tiết
    private JLabel lblGia; 
    private JLabel lblChiTiet1; // THÊM: Kích cỡ, Màu sắc
    private JLabel lblChiTiet2; // THÊM: Chất liệu, Thương hiệu
    private JLabel lblCongDung; // THÊM: Công dụng (Nếu có)
    private JLabel lblSoLuongTon; 

    public ProductItemPanel(SanPhamChiTietView itemData, BanHang parentView) {
        this.itemData = itemData;
        this.parentView = parentView; 
        
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS)); 
        setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1));
        setPreferredSize(new Dimension(180, 280)); 
        
        initComponents();
        displayData();
        addClickEvent(); 
    }

    private void initComponents() {
        lblHinhAnh = new JLabel();
        lblHinhAnh.setAlignmentX(Component.CENTER_ALIGNMENT); 
        lblHinhAnh.setPreferredSize(new Dimension(160, 160)); 
        lblHinhAnh.setBorder(BorderFactory.createEtchedBorder());
        
        lblTenSP = new JLabel();
        lblTenSP.setFont(new Font("Arial", Font.BOLD, 12));
        lblTenSP.setAlignmentX(Component.CENTER_ALIGNMENT);
        lblTenSP.setHorizontalAlignment(SwingConstants.CENTER); 
        
        // THÊM: Nhãn Mã SPCT
        lblMaSPCT = new JLabel();
        lblMaSPCT.setFont(new Font("Arial", Font.ITALIC, 10));
        lblMaSPCT.setForeground(Color.DARK_GRAY);
        lblMaSPCT.setAlignmentX(Component.CENTER_ALIGNMENT);
        lblMaSPCT.setHorizontalAlignment(SwingConstants.CENTER); 
        
        // Nhãn Giá
        lblGia = new JLabel();
        lblGia.setFont(new Font("Arial", Font.BOLD, 13)); 
        lblGia.setForeground(new Color(192, 57, 43)); 
        lblGia.setAlignmentX(Component.CENTER_ALIGNMENT);
        lblGia.setHorizontalAlignment(SwingConstants.CENTER); 
        
        // THÊM: Nhãn Chi tiết 1 (Kích cỡ, Màu sắc)
        lblChiTiet1 = new JLabel();
        lblChiTiet1.setFont(new Font("Arial", Font.PLAIN, 10));
        lblChiTiet1.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        // THÊM: Nhãn Chi tiết 2 (Chất liệu, Thương hiệu)
        lblChiTiet2 = new JLabel();
        lblChiTiet2.setFont(new Font("Arial", Font.PLAIN, 10));
        lblChiTiet2.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        // THÊM: Nhãn Công dụng (Tùy chọn)
        lblCongDung = new JLabel();
        lblCongDung.setFont(new Font("Arial", Font.PLAIN, 10));
        lblCongDung.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Nhãn Số lượng tồn
        lblSoLuongTon = new JLabel();
        lblSoLuongTon.setFont(new Font("Arial", Font.PLAIN, 11));
        lblSoLuongTon.setForeground(Color.GRAY);
        lblSoLuongTon.setAlignmentX(Component.CENTER_ALIGNMENT);
        lblSoLuongTon.setHorizontalAlignment(SwingConstants.CENTER); 

        // Sắp xếp các thành phần
        add(Box.createVerticalStrut(10)); 
        add(lblHinhAnh);
        add(Box.createVerticalStrut(5));
        add(lblTenSP);
        add(lblMaSPCT); // Đặt Mã SPCT dưới Tên SP
        add(Box.createVerticalStrut(2)); 
        add(lblGia); 
        add(Box.createVerticalStrut(2)); 
        add(lblChiTiet1); // Kích cỡ, Màu sắc
        add(lblChiTiet2); // Chất liệu, Thương hiệu
        add(lblCongDung); // Công dụng
        add(Box.createVerticalStrut(2));
        add(lblSoLuongTon); 
        add(Box.createVerticalGlue()); 
    }

    private void addClickEvent() {
        this.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                parentView.addProductToCart(itemData); 
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                setBackground(new Color(240, 240, 240)); 
            }

            @Override
            public void mouseExited(MouseEvent e) {
                setBackground(UIManager.getColor("Panel.background"));
            }
        });
    }

    private void displayData() {
        if (itemData == null) {
            lblTenSP.setText("Sản phẩm lỗi");
            lblMaSPCT.setText("");
            lblGia.setText("");
            lblChiTiet1.setText("");
            lblChiTiet2.setText("");
            lblCongDung.setText("");
            lblSoLuongTon.setText("");
            return;
        }
        
        loadAndSetImage(itemData.getHinhAnh());

        lblTenSP.setText(itemData.getTenSanPham()); 
        
        // HIỂN THỊ: Mã sản phẩm chi tiết
        lblMaSPCT.setText("(" + itemData.getMaSanPhamChiTiet() + ")");
        
        // HIỂN THỊ: Giá
        BigDecimal giaBan = itemData.getGiaBanLe();
        NumberFormat nf = NumberFormat.getCurrencyInstance(new Locale("vi", "VN"));
        nf.setMaximumFractionDigits(0); 
        lblGia.setText(nf.format(giaBan));
        
        // HIỂN THỊ: Chi tiết 1 (Kích cỡ, Màu sắc)
        String kichCo = itemData.getTenKichCo() != null ? itemData.getTenKichCo() : "N/A";
        String mauSac = itemData.getTenMau() != null ? itemData.getTenMau() : "N/A";
        lblChiTiet1.setText("Kích cỡ: " + kichCo + " | Màu: " + mauSac);
        
        // HIỂN THỊ: Chi tiết 2 (Chất liệu, Thương hiệu)
        String chatLieu = itemData.getTenChatLieu() != null ? itemData.getTenChatLieu() : "N/A";
        String thuongHieu = itemData.getTenThuongHieu() != null ? itemData.getTenThuongHieu() : "N/A";
        lblChiTiet2.setText("CL: " + chatLieu + " | TH: " + thuongHieu);
        
        // HIỂN THỊ: Công dụng (Bạn có thể cập nhật logic này sau)
        // Hiện tại, do không có thuộc tính trong SanPhamChiTietView, ta đặt trống
        lblCongDung.setText(""); // Ví dụ: "Dùng cho mùa hè"
        
        // HIỂN THỊ: Số lượng tồn
        lblSoLuongTon.setText("SL Tồn: " + itemData.getSoLuongTon());
        
        // Tùy chọn: Đổi màu SL Tồn nếu sản phẩm sắp hết
        if (itemData.getSoLuongTon() < 10) {
            lblSoLuongTon.setForeground(new Color(230, 126, 34)); 
        } else {
            lblSoLuongTon.setForeground(Color.GRAY);
        }
    }

    private void loadAndSetImage(String fileName) {
        if (fileName == null || fileName.isEmpty()) {
            lblHinhAnh.setText("No Image");
            lblHinhAnh.setIcon(null);
            return;
        }
        
        String resourcePath = "/image/" + fileName; 
        
        try {
            java.net.URL imageUrl = getClass().getResource(resourcePath);
            
            if (imageUrl != null) {
                ImageIcon icon = new ImageIcon(imageUrl);
                Image image = icon.getImage().getScaledInstance(
                    lblHinhAnh.getPreferredSize().width, 
                    lblHinhAnh.getPreferredSize().height, 
                    Image.SCALE_SMOOTH);
                lblHinhAnh.setIcon(new ImageIcon(image));
                lblHinhAnh.setText(null); 
            } else {
                lblHinhAnh.setIcon(null);
                lblHinhAnh.setText("Ảnh không tìm thấy");
            }
        } catch (Exception e) {
            e.printStackTrace();
            lblHinhAnh.setIcon(null);
            lblHinhAnh.setText("Lỗi tải ảnh");
        }
    }
    
    public void updateSoLuongTon(int newSoLuongTon) {
    // 1. Cập nhật dữ liệu trong đối tượng itemData
    this.itemData.setSoLuongTon(newSoLuongTon);

    // 2. Cập nhật nhãn hiển thị
    lblSoLuongTon.setText("SL Tồn: " + newSoLuongTon);

    // 3. Cập nhật logic màu cảnh báo (nếu cần)
    if (newSoLuongTon < 10) {
        lblSoLuongTon.setForeground(new Color(230, 126, 34)); // Cam/Đỏ cảnh báo
    } else {
        lblSoLuongTon.setForeground(Color.GRAY);
    }
    
    // Yêu cầu repaint để giao diện hiển thị thay đổi ngay lập tức
    this.revalidate();
    this.repaint();
}
    
    // Trong class ho_tro.ProductItemPanel.java

// ... (Sau phương thức updateSoLuongTon hoặc cuối class)

/**
 * Cung cấp quyền truy cập công khai vào đối tượng dữ liệu sản phẩm.
 * Đây là phương thức cần thiết để class BanHang có thể so sánh mã SPCT.
 */
public SanPhamChiTietView getItemData() {
    return this.itemData;
}

// ...
}