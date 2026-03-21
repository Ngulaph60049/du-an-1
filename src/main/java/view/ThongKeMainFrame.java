/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package view;

import java.awt.BorderLayout;
import javax.swing.JFrame;
import javax.swing.JTabbedPane;
import javax.swing.SwingUtilities;
/**
 *
 * @author Admin
 */
public class ThongKeMainFrame extends javax.swing.JFrame {

     private JTabbedPane tabThongKe;
    /**
     * Creates new form ThongKeMainFrame
     */
    public ThongKeMainFrame() {
        initComponents();
    }
    
    private void initComponents() {
        setTitle("Hệ thống thống kê FCap");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        tabThongKe = new JTabbedPane();

        // 3 màn thống kê chính
     tabThongKe.addTab("Doanh thu", new ThongKeDoanhThuPanel());
        tabThongKe.addTab("Sản phẩm", new ThongKeSanPhamPanel());
        tabThongKe.addTab("Nhân viên", new ThongKeNhanVienPanel());

        add(tabThongKe, BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null); // căn giữa màn hình
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new ThongKeMainFrame().setVisible(true);
        });
    }

/*
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    /**
     * @param args the command line arguments
*/

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
