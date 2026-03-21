/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package view;

import dao.impl.NhapMaGiamGiaDao;
import dao.impl.SanPhamChiTietDAO; 
import entity.KhuyenMaiDisplay;
import entity.ProductDetailDisplay;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.List;
import javax.swing.table.DefaultTableModel;
import javax.swing.JDialog;
import javax.swing.JOptionPane;
import view.BanHang; 

/**
 *
 * @author Lenovo
 */
public class NhapMaGiamGia extends javax.swing.JPanel {
   private DefaultTableModel model = new DefaultTableModel();

    private entity.KhuyenMai km = new entity.KhuyenMai();
   
   
    private NhapMaGiamGiaDao nhapMaGiamGiaDao = new NhapMaGiamGiaDao(); 
    // THÊM THUỘC TÍNH DAO ĐỂ GỌI PHƯƠNG THỨC KHÔNG TĨNH
    private SanPhamChiTietDAO spctDAO = new SanPhamChiTietDAO();

    // KHAI BÁO BIẾN CHO PHẦN GIAO TIẾP VỚI BANHANG
    private BanHang banHangPanel;
    private JDialog parentDialog;
    
    public NhapMaGiamGia() {
      
        initComponents();
        
         model.addColumn("Mã KM");
        model.addColumn("Tên KM");
        model.addColumn("Ngày bắt đầu");
        model.addColumn("Ngày kết thúc");
        model.addColumn("Tên sản phẩm");
        model.addColumn("Mức giảm giá");
        model.addColumn("Trạng thái");
        tbl_KhuyenMai.setModel(model);
        fillTable();
        tbl_KhuyenMai.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbl_KhuyenMaiMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(tbl_KhuyenMai);
        
        fillTableSanPham();
    }
    
    // Constructor có tham số (Sử dụng để truyền tham chiếu)
    public NhapMaGiamGia(BanHang banHangPanel, JDialog parentDialog) {
        this(); // Gọi constructor cũ để khởi tạo các thành phần
        this.banHangPanel = banHangPanel;
        this.parentDialog = parentDialog;
    }
    
    
    
   // Trong view.NhapMaGiamGia.java

public void fillTable() {
    model.setRowCount(0);
    // 1. Gọi DAO mới
    List<KhuyenMaiDisplay> kmList = nhapMaGiamGiaDao.getAllForDisplay(); 
    
    // 2. Đổ dữ liệu vào bảng
    for (KhuyenMaiDisplay km : kmList) {
        model.addRow(new Object[]{
            km.getMaKhuyenMai(),
            km.getTenKhuyenMai(),
            km.getNgayBatDau(),
            km.getNgayKetThuc(),
            km.getTenSanPhamApDung(), // <-- Đổ dữ liệu Tên Sản phẩm
            km.getMucGiamGia(),       // <-- Đổ dữ liệu Mức giảm giá
            km.getTrangThaiHienThi()  // <-- Đổ dữ liệu Trạng thái
        });
    }
}

  // Trong view.NhapMaGiamGia.java

// Trong view.NhapMaGiamGia.java

public void showDetail() {
    int selectedRow = tbl_KhuyenMai.getSelectedRow();
    
    // 1. Kiểm tra xem người dùng đã chọn dòng nào chưa
    if (selectedRow < 0) {
        JOptionPane.showMessageDialog(this, "Vui lòng chọn một Mã Khuyến Mãi để áp dụng.", 
                                      "Lỗi chọn", JOptionPane.WARNING_MESSAGE);
        return;
    }
    
    try {
        // Lấy các giá trị cần thiết từ bảng
        String maKM = tbl_KhuyenMai.getValueAt(selectedRow, 0).toString();
        String mucGiamGia = tbl_KhuyenMai.getValueAt(selectedRow, 5).toString();
        String trangThai = tbl_KhuyenMai.getValueAt(selectedRow, 6).toString();

        // 2. 🔥 KIỂM TRA LOGIC: Chỉ áp dụng KM đang 'Còn hạn'
        if (!trangThai.equalsIgnoreCase("Còn hạn")) {
            JOptionPane.showMessageDialog(this, 
                                          "Khuyến mãi này không ở trạng thái 'Còn hạn'.",
                                          "Không thể áp dụng", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // 3. GỌI PHƯƠNG THỨC TRUYỀN DỮ LIỆU ĐẾN PANEL BÁN HÀNG
        if (banHangPanel != null) {
            
            // 🔥 THAY ĐỔI LOGIC KHI ÁP DỤNG KM: 
            // - Đặt Mã KM
            // - Đặt Quy tắc giảm giá (RawDiscountRule) là mức giảm KM
            // *Lưu ý: Nếu cần xóa giá trị Giảm giá Trực tiếp cũ, bạn nên làm trong BanHang Panel*
            
            banHangPanel.setRawDiscountRule(mucGiamGia);
            banHangPanel.setMaKhuyenMai(maKM);
            
            JOptionPane.showMessageDialog(this, 
                                          "Đã áp dụng Mã KM: " + maKM + " với mức giảm: " + mucGiamGia + ".",
                                          "Áp dụng thành công", JOptionPane.INFORMATION_MESSAGE);
            
            // 4. Đóng dialog chứa panel này sau khi chọn xong
            if (parentDialog != null) {
                parentDialog.dispose();
            }
        } else {
            // Trường hợp này không xảy ra nếu bạn luôn truyền BanHangPanel vào constructor
             JOptionPane.showMessageDialog(this, "Lỗi: Không tìm thấy Panel Bán Hàng để truyền dữ liệu.", 
                                          "Lỗi nội bộ", JOptionPane.ERROR_MESSAGE);
        }
        
    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Lỗi khi xử lý chi tiết khuyến mãi: " + e.getMessage(), 
                                      "Lỗi hệ thống", JOptionPane.ERROR_MESSAGE);
    }
}
    
    private void fillTableSanPham() {
        // Tên các cột theo giao diện: Mã SPCT, Tên sản phẩm, Màu sắc, Kích cỡ, Giá bán, Số lượng
        String[] columns = {"Mã SPCT", "Tên sản phẩm", "Màu sắc", "Kích cỡ", "Giá bán", "Số lượng"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);

        try {
           
            List<entity.SanPhamChiTietView> list = spctDAO.selectAll(); 
            
        // SỬA DÒNG NÀY: Dùng kiểu SanPhamChiTietView
        for (entity.SanPhamChiTietView item : list) {
            model.addRow(new Object[]{
                item.getMaSanPhamChiTiet(), // Đảm bảo getter đúng (thay cho getMaSPCT)
                item.getTenSanPham(),
                item.getTenMau(),
                item.getTenKichCo(),
                item.getGiaBanLe(), // Đảm bảo getter đúng (thay cho getGiaBan)
                item.getSoLuongTon()
            });
        
            }

        } catch (Exception e) {
            System.err.println("Lỗi đổ dữ liệu lên bảng: " + e.getMessage());
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jTextField2 = new javax.swing.JTextField();
        jComboBox1 = new javax.swing.JComboBox<>();
        jButton2 = new javax.swing.JButton();
        jSeparator1 = new javax.swing.JSeparator();
        jScrollPane2 = new javax.swing.JScrollPane();
        tbl_KhuyenMai = new javax.swing.JTable();

        setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        jLabel1.setText("Mã giảm giá");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        jLabel2.setText("Giảm giá trực tiếp");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel3.setText("Nhập giá trị bạn muốn giảm:");

        jTextField2.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N

        jComboBox1.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "%", "VND" }));

        jButton2.setBackground(new java.awt.Color(255, 153, 0));
        jButton2.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jButton2.setForeground(new java.awt.Color(255, 255, 255));
        jButton2.setText("Thêm giảm giá");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        jSeparator1.setBackground(new java.awt.Color(0, 0, 0));

        tbl_KhuyenMai.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "Mã KM", "Tên KM", "Ngày bắt đầu", "Ngày kết thúc", "Tên sản phẩm", "Mức giảm giá", "Trang thái"
            }
        ));
        tbl_KhuyenMai.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbl_KhuyenMaiMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(tbl_KhuyenMai);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(34, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel3)
                        .addGap(327, 327, 327))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, 322, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(52, 52, 52)
                        .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, 109, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 191, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(84, 84, 84))))
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jSeparator1, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(305, 305, 305)
                                .addComponent(jLabel1))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(271, 271, 271)
                                .addComponent(jLabel2))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(37, 37, 37)
                                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 746, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(0, 55, Short.MAX_VALUE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 245, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 19, Short.MAX_VALUE)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(41, 41, 41)
                .addComponent(jLabel2)
                .addGap(18, 18, 18)
                .addComponent(jLabel3)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(22, 22, 22))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(24, 24, 24))))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void tbl_KhuyenMaiMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbl_KhuyenMaiMouseClicked
        // TODO add your handling code here:
       showDetail();
    }//GEN-LAST:event_tbl_KhuyenMaiMouseClicked

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
   String giaTriGiamStr = jTextField2.getText().trim();
    String loaiGiam = (String) jComboBox1.getSelectedItem();
    
    if (giaTriGiamStr.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Vui lòng nhập giá trị giảm giá trực tiếp.", "Lỗi", JOptionPane.WARNING_MESSAGE);
        return;
    }

    try {
        Double.parseDouble(giaTriGiamStr); 
        
        String giaTriApDung = giaTriGiamStr + loaiGiam;
        
        if (banHangPanel != null) {
            // 🔥 SỬA: Thay thế setGiaTriGiamGia bằng setRawDiscountRule
            banHangPanel.setRawDiscountRule(giaTriApDung);
            banHangPanel.setMaKhuyenMai(null); 

            JOptionPane.showMessageDialog(this, 
                        "Áp dụng giảm giá trực tiếp: " + giaTriApDung,
                        "Thông báo", JOptionPane.INFORMATION_MESSAGE);
            
            if (parentDialog != null) {
                parentDialog.dispose();
            }
        }
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "Giá trị giảm giá phải là số hợp lệ.", "Lỗi nhập liệu", JOptionPane.ERROR_MESSAGE);
    }
    }//GEN-LAST:event_jButton2ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton2;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTable tbl_KhuyenMai;
    // End of variables declaration//GEN-END:variables
}
