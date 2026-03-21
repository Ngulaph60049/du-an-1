/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package view;


import ho_tro.XacThuc;
import java.awt.BorderLayout;
import java.awt.Color;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

/**
 *
 * @author Lenovo
 */
public class Main_Menu extends javax.swing.JFrame {
      private javax.swing.JLabel selectedMenuLabel;
  // Đặt màu cố định cho dễ quản lý
    private final Color COLOR_DEFAULT_BG = new Color(0, 0, 0); // Màu nền gốc (Đen)
    private final Color COLOR_HOVER_BG = new Color(255, 140, 0); // Màu Cam (Orange)
    private final Color COLOR_SELECTED_BG = new Color(255, 140, 0); // Màu Cam (Orange)
    
    private final Color COLOR_DEFAULT_FG = Color.WHITE; // Màu chữ gốc
    private final Color COLOR_SELECTED_FG = Color.BLACK; // Màu chữ khi được chọn (đổi sang đen để nổi bật trên nền cam)
    /**
     * Creates new form Main_Menu
     */
    public Main_Menu() {
        initComponents();
        
        // --- Bổ sung: Đảm bảo các JLabel có thể hiển thị màu nền (Opaque) ---
        setLabelsOpaque();
        
        displayLoggedInUser();
        
        // 2. Thiết lập mặc định cho tất cả các JLabel (NỀN ĐEN, CHỮ TRẮNG)
    java.util.List<JLabel> menuLabels = java.util.Arrays.asList(
        jLabel2, jLabel3, jLabel4, jLabel5, jLabel6, jLabel7, jLabel8, jLabel9, jLabel10
    );
    
    for (JLabel label : menuLabels) {
        label.setBackground(COLOR_DEFAULT_BG); // Nền Đen
        label.setForeground(COLOR_DEFAULT_FG); // Chữ Trắng
    }
        
         setMenuHoverEffect(jLabel2); // Bán hàng
    setMenuHoverEffect(jLabel3); // Khách hàng
    setMenuHoverEffect(jLabel4); // Sản phẩm
    setMenuHoverEffect(jLabel5); // Khuyến mại
    setMenuHoverEffect(jLabel6); // Nhân viên
    setMenuHoverEffect(jLabel7); // Thống kê
    setMenuHoverEffect(jLabel8); // Hóa đơn
    setMenuHoverEffect(jLabel9); // Tài khoản
  
       
    
  // Thiết lập trạng thái mặc định cho nút đầu tiên (jLabel2 - Bán hàng)
        jLabel2.setBackground(COLOR_SELECTED_BG); // Đặt màu Cam cho nền
        jLabel2.setForeground(COLOR_SELECTED_FG); // Đặt màu chữ Đen
        selectedMenuLabel = jLabel2;
       
        BanHang panelBanHang = new BanHang();
        showPanel(panelBanHang);
        
        this.setExtendedState(JFrame.MAXIMIZED_BOTH);
    }
  private void setLabelsOpaque() {
        jLabel2.setOpaque(true);
        jLabel3.setOpaque(true);
        jLabel4.setOpaque(true);
        jLabel5.setOpaque(true);
        jLabel6.setOpaque(true);
        jLabel7.setOpaque(true);
        jLabel8.setOpaque(true);
        jLabel9.setOpaque(true);
        jLabel10.setOpaque(true);
    }
    
    // Giữ nguyên phương thức showPanel
    public void showPanel (javax.swing.JPanel panel){
        main.removeAll();
        main.add(panel, BorderLayout.CENTER);
        main.revalidate();
        main.repaint();
    }
    
   
private void setMenuHoverEffect(javax.swing.JLabel label) {
    label.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            // Chỉ đổi màu khi hover nếu label không phải là label đang được chọn
            if (label != selectedMenuLabel) {
                label.setBackground(COLOR_HOVER_BG); // Đổi nền sang màu Cam khi hover
                label.setForeground(COLOR_SELECTED_FG); // Đổi chữ sang Đen
            }
        }

        @Override
        public void mouseExited(java.awt.event.MouseEvent evt) {
            // Chỉ trả về trạng thái ban đầu nếu label không phải là label đang được chọn
            if (label != selectedMenuLabel) {
                label.setBackground(COLOR_DEFAULT_BG); // Trả về nền Đen
                label.setForeground(COLOR_DEFAULT_FG); // Trả về chữ Trắng
            }
        }
    });
}

private void displayLoggedInUser() {
        String tenNV = XacThuc.getTenNhanVien();
        if (tenNV != null) {
            jLabelTenNhanVienDangNhap.setText("Chào, " + tenNV); 
        } else {
            jLabelTenNhanVienDangNhap.setText("Guest");
        }
    }

private void handleMenuClick(javax.swing.JLabel currentLabel, JPanel targetPanel) {
        // 1. Đặt lại trạng thái ban đầu cho nút đã được chọn trước đó
        if (selectedMenuLabel != null) {
            selectedMenuLabel.setBackground(COLOR_DEFAULT_BG); // Trả về nền Đen
            selectedMenuLabel.setForeground(COLOR_DEFAULT_FG); // Trả về chữ Trắng
        }

        // 2. Thiết lập trạng thái "đang chọn" cho nút hiện tại
        currentLabel.setBackground(COLOR_SELECTED_BG); // Đặt nền Cam
        currentLabel.setForeground(COLOR_SELECTED_FG); // Đặt chữ Đen
        selectedMenuLabel = currentLabel; // Cập nhật nút đang được chọn

        // 3. Hiển thị panel tương ứng
        if (targetPanel != null) {
             showPanel(targetPanel);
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

        jPanel2 = new javax.swing.JPanel();
        jLabelTenNhanVienDangNhap = new javax.swing.JLabel();
        main = new javax.swing.JPanel();
        jPanel6 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        Logo = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setIconImage(java.awt.Toolkit.getDefaultToolkit().getImage(getClass().getResource("/image/Logoooooo.png")));

        jPanel2.setBackground(new java.awt.Color(0, 0, 0));
        jPanel2.setPreferredSize(new java.awt.Dimension(1500, 753));

        jLabelTenNhanVienDangNhap.setFont(new java.awt.Font("Segoe UI", 1, 30)); // NOI18N
        jLabelTenNhanVienDangNhap.setForeground(new java.awt.Color(255, 255, 255));
        jLabelTenNhanVienDangNhap.setText("......");

        main.setLayout(new java.awt.BorderLayout());

        jPanel6.setBackground(new java.awt.Color(0, 0, 0));

        jLabel2.setBackground(new java.awt.Color(255, 255, 255));
        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 19)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/Ban_hang.png"))); // NOI18N
        jLabel2.setText("Bán hàng");
        jLabel2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel2jLabel2MouseClicked(evt);
            }
        });

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 19)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/KHHHHHH.png"))); // NOI18N
        jLabel3.setText("Khách hàng");
        jLabel3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel3jLabel3MouseClicked(evt);
            }
        });

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 19)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/san_pham.png"))); // NOI18N
        jLabel4.setText("Sản phẩm");
        jLabel4.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel4jLabel4MouseClicked(evt);
            }
        });

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 19)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/khuyen_mai.png"))); // NOI18N
        jLabel5.setText("Khuyến mại");
        jLabel5.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel5jLabel5MouseClicked(evt);
            }
        });

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 19)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/nhan_vien.png"))); // NOI18N
        jLabel6.setText("Nhân viên");
        jLabel6.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel6jLabel6MouseClicked(evt);
            }
        });

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 19)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/thong_ke.png"))); // NOI18N
        jLabel7.setText("Thống kê");
        jLabel7.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel7jLabel7MouseClicked(evt);
            }
        });

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 19)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/hoa_don.png"))); // NOI18N
        jLabel8.setText("Hóa đơn");
        jLabel8.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel8jLabel8MouseClicked(evt);
            }
        });

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 19)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(255, 255, 255));
        jLabel9.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/he_thong.png"))); // NOI18N
        jLabel9.setText("Hệ thống");
        jLabel9.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel9jLabel9MouseClicked(evt);
            }
        });

        jLabel10.setFont(new java.awt.Font("Segoe UI", 1, 19)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(255, 255, 255));
        jLabel10.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/Thoat.png"))); // NOI18N
        jLabel10.setText("Đăng xuất");
        jLabel10.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel10jLabel9MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, 199, Short.MAX_VALUE)
            .addComponent(jLabel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jLabel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jLabel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jLabel9, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jLabel10, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 59, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 59, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 59, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 59, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(136, Short.MAX_VALUE))
        );

        jPanel6Layout.linkSize(javax.swing.SwingConstants.VERTICAL, new java.awt.Component[] {jLabel10, jLabel4, jLabel5, jLabel7, jLabel8, jLabel9});

        Logo.setFont(new java.awt.Font("Segoe UI", 1, 30)); // NOI18N
        Logo.setForeground(new java.awt.Color(255, 255, 255));
        Logo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/Logoooooo.png"))); // NOI18N
        Logo.setText("FCap");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(main, javax.swing.GroupLayout.PREFERRED_SIZE, 1247, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addComponent(Logo, javax.swing.GroupLayout.PREFERRED_SIZE, 163, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabelTenNhanVienDangNhap)
                .addGap(137, 137, 137))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(14, 14, 14)
                        .addComponent(jLabelTenNhanVienDangNhap))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(Logo)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(main, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, 1458, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, 800, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jLabel2jLabel2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel2jLabel2MouseClicked

      handleMenuClick(jLabel2, new BanHang());
    }//GEN-LAST:event_jLabel2jLabel2MouseClicked

    private void jLabel3jLabel3MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel3jLabel3MouseClicked
       handleMenuClick(jLabel3, new KhachHang());
    }//GEN-LAST:event_jLabel3jLabel3MouseClicked

    private void jLabel4jLabel4MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel4jLabel4MouseClicked
      handleMenuClick(jLabel4, new SanPham());
    }//GEN-LAST:event_jLabel4jLabel4MouseClicked

    private void jLabel5jLabel5MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel5jLabel5MouseClicked
       handleMenuClick(jLabel5, new KhuyenMai());
    }//GEN-LAST:event_jLabel5jLabel5MouseClicked

    private void jLabel6jLabel6MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel6jLabel6MouseClicked
       handleMenuClick(jLabel6, new NhanVien());
    }//GEN-LAST:event_jLabel6jLabel6MouseClicked

    private void jLabel7jLabel7MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel7jLabel7MouseClicked
   // 1. Đặt lại trạng thái ban đầu cho nút đã được chọn trước đó
        if (selectedMenuLabel != null) {
            selectedMenuLabel.setBackground(COLOR_DEFAULT_BG); 
            selectedMenuLabel.setForeground(COLOR_DEFAULT_FG);
        }

        // 2. Áp dụng hiệu ứng màu Cam cho nút hiện tại
        jLabel7.setBackground(COLOR_SELECTED_BG);
        jLabel7.setForeground(COLOR_SELECTED_FG);
        selectedMenuLabel = jLabel7;

        // 3. Khởi tạo và hiển thị cửa sổ Thống kê mới (top-level window)
        // Giả định class ThongKeMainFrame đã tồn tại
        ThongKeMainFrame frameThongKe = new ThongKeMainFrame();
        frameThongKe.setVisible(true);
    
    }//GEN-LAST:event_jLabel7jLabel7MouseClicked

    private void jLabel8jLabel8MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel8jLabel8MouseClicked
       handleMenuClick(jLabel8, new HoaDon());
    }//GEN-LAST:event_jLabel8jLabel8MouseClicked

    private void jLabel9jLabel9MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel9jLabel9MouseClicked
       handleMenuClick(jLabel9, new CauHinhHeThong());
    }//GEN-LAST:event_jLabel9jLabel9MouseClicked

    private void jLabel10jLabel9MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel10jLabel9MouseClicked
    // Đăng xuất: Xử lý màu sắc tạm thời
        JLabel lastSelected = selectedMenuLabel;
        
        // Đặt màu cam tạm thời cho nút Đăng xuất
        jLabel10.setBackground(COLOR_SELECTED_BG); 
        jLabel10.setForeground(COLOR_SELECTED_FG); 
        
        // 2. Hiển thị hộp thoại xác nhận
        int dialogResult = JOptionPane.showConfirmDialog(
            this, 
            "Bạn có chắc chắn muốn đăng xuất khỏi hệ thống không?", 
            "Xác nhận Đăng xuất", 
            JOptionPane.YES_NO_OPTION, 
            JOptionPane.QUESTION_MESSAGE
        );
        
        // 3. Xử lý kết quả
        if (dialogResult == JOptionPane.YES_OPTION) {
            
            try {
                ho_tro.XacThuc.logout();
            } catch (Exception e) {
                System.err.println("Lỗi khi xóa Session: " + e.getMessage());
            }
            
            try {
                view.DangNhap loginFrame = new view.DangNhap();
                loginFrame.setVisible(true);
            } catch (Exception e) {
                 JOptionPane.showMessageDialog(this, "Không thể khởi tạo cửa sổ Đăng nhập.", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
            
            // Đóng cửa sổ Main Menu hiện tại
            this.dispose(); 
            
        } else {
            // Nếu người dùng chọn KHÔNG (No), trả lại màu sắc mặc định cho nút Đăng xuất
            jLabel10.setBackground(COLOR_DEFAULT_BG); 
            jLabel10.setForeground(COLOR_DEFAULT_FG); 
            
            // Đảm bảo nút đang được chọn trước đó vẫn giữ màu Cam
            if (lastSelected != null) {
                lastSelected.setBackground(COLOR_SELECTED_BG);
                lastSelected.setForeground(COLOR_SELECTED_FG);
                selectedMenuLabel = lastSelected; // Khôi phục lại nút đã chọn
            }
        }
    }//GEN-LAST:event_jLabel10jLabel9MouseClicked

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(Main_Menu.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Main_Menu.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Main_Menu.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Main_Menu.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Main_Menu().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel Logo;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JLabel jLabelTenNhanVienDangNhap;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel main;
    // End of variables declaration//GEN-END:variables
}
