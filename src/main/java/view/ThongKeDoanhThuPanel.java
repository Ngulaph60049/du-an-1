/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package view;

import dao.impl.ThongKeDAO;
import java.awt.BorderLayout;
import java.util.Calendar;
import java.util.List;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JRadioButton;
import javax.swing.ButtonGroup;
import javax.swing.table.DefaultTableModel;
import entity.DoanhThuThoiGian;

public class ThongKeDoanhThuPanel extends javax.swing.JPanel {


    private ThongKeDAO thongKeDAO = new ThongKeDAO();
    private DefaultTableModel tableModel;

    private JTable tblDoanhThu;
    private JComboBox<String> cboNam;
    private JButton btnXem;
    private JRadioButton rdoTheoThang;
    private JRadioButton rdoTheoNam;
    private ButtonGroup btnGroupKieu;
    private SimpleBarChartPanel chartPanel;

    public ThongKeDoanhThuPanel() {
        initUI();
        initCustom();
    }

    private void initUI() {
        setLayout(new BorderLayout());

        // ====== Thanh filter trên cùng ======
        JPanel pnlTop = new JPanel();
        JLabel lblNam = new JLabel("Năm:");
        cboNam = new JComboBox<>();
        btnXem = new JButton("Xem");
        rdoTheoThang = new JRadioButton("Theo tháng");
        rdoTheoNam = new JRadioButton("Theo năm");

        btnGroupKieu = new ButtonGroup();
        btnGroupKieu.add(rdoTheoThang);
        btnGroupKieu.add(rdoTheoNam);
        rdoTheoThang.setSelected(true);

        pnlTop.add(lblNam);
        pnlTop.add(cboNam);
        pnlTop.add(btnXem);
        pnlTop.add(rdoTheoThang);
        pnlTop.add(rdoTheoNam);

        add(pnlTop, BorderLayout.NORTH);

        // ====== Bảng ở giữa ======
        tblDoanhThu = new JTable();
        tblDoanhThu.setModel(new DefaultTableModel(
                new Object[][]{},
                new String[]{"STT", "Tháng", "Năm", "Doanh thu"}
        ));
        JScrollPane scroll = new JScrollPane(tblDoanhThu);

        // ====== Biểu đồ phía dưới ======
        chartPanel = new SimpleBarChartPanel();
        chartPanel.setTitle("Biểu đồ doanh thu");

        JPanel pnlCenter = new JPanel(new BorderLayout());
        pnlCenter.add(scroll, BorderLayout.CENTER);
        pnlCenter.add(chartPanel, BorderLayout.SOUTH);
        chartPanel.setPreferredSize(new java.awt.Dimension(400, 250));

        add(pnlCenter, BorderLayout.CENTER);

        // ====== Sự kiện nút Xem ======
        btnXem.addActionListener(e -> onXem());
    }

    private void initCustom() {
        // combobox năm
        int currentYear = Calendar.getInstance().get(Calendar.YEAR);
        DefaultComboBoxModel<String> modelNam = new DefaultComboBoxModel<>();
        for (int y = currentYear; y >= currentYear - 5; y--) {
            modelNam.addElement(String.valueOf(y));
        }
        cboNam.setModel(modelNam);
        cboNam.setSelectedItem(String.valueOf(currentYear));

        tableModel = (DefaultTableModel) tblDoanhThu.getModel();

        // load ban đầu
        loadDoanhThuTheoThang();
    }

    private void onXem() {
        if (rdoTheoThang.isSelected()) {
            loadDoanhThuTheoThang();
        } else {
            loadDoanhThuTheoNam();
        }
    }

    private void loadDoanhThuTheoThang() {
        tableModel.setRowCount(0);
        int nam = Integer.parseInt(cboNam.getSelectedItem().toString());

        List<DoanhThuThoiGian> list = thongKeDAO.getDoanhThuTheoThang(nam);
        int stt = 1;
        for (DoanhThuThoiGian dt : list) {
            tableModel.addRow(new Object[]{
                stt++,
                dt.getThang(),
                dt.getNam(),
                dt.getDoanhThu()
            });
        }

        // cập nhật dữ liệu cho biểu đồ
        String[] labels = new String[list.size()];
        double[] values = new double[list.size()];
        for (int i = 0; i < list.size(); i++) {
            labels[i] = "T" + list.get(i).getThang();
            values[i] = list.get(i).getDoanhThu();
        }
        chartPanel.setTitle("Doanh thu theo tháng năm " + nam);
        chartPanel.setData(labels, values);
    }

    private void loadDoanhThuTheoNam() {
        tableModel.setRowCount(0);
        List<DoanhThuThoiGian> list = thongKeDAO.getDoanhThuTheoNam();
        int stt = 1;
        for (DoanhThuThoiGian dt : list) {
            tableModel.addRow(new Object[]{
                stt++,
                null,
                dt.getNam(),
                dt.getDoanhThu()
            });
        }

        String[] labels = new String[list.size()];
        double[] values = new double[list.size()];
        for (int i = 0; i < list.size(); i++) {
            labels[i] = String.valueOf(list.get(i).getNam());
            values[i] = list.get(i).getDoanhThu();
        }
        chartPanel.setTitle("Doanh thu theo năm");
        chartPanel.setData(labels, values);
    }   

/*
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">                          
    private void initComponents() {

        btnGroupKieu = new javax.swing.ButtonGroup();
        jLabel1 = new javax.swing.JLabel();
        cboNam = new javax.swing.JComboBox<>();
        btnXem = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblDoanhThu = new javax.swing.JTable();
        rdoTheoThang = new javax.swing.JRadioButton();
        rdoTheoNam = new javax.swing.JRadioButton();

        jLabel1.setText("Năm:");

        cboNam.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "2024" }));

        btnXem.setText("Xem");
        btnXem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnXemActionPerformed(evt);
            }
        });

        tblDoanhThu.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "STT", "Tháng", "Năm", "Doanh thu"
            }
        ));
        jScrollPane1.setViewportView(tblDoanhThu);

        btnGroupKieu.add(rdoTheoThang);
        rdoTheoThang.setSelected(true);
        rdoTheoThang.setText("Theo tháng");

        btnGroupKieu.add(rdoTheoNam);
        rdoTheoNam.setText("Theo năm");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 580, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(cboNam, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnXem)
                        .addGap(18, 18, 18)
                        .addComponent(rdoTheoThang)
                        .addGap(18, 18, 18)
                        .addComponent(rdoTheoNam)
                        .addGap(0, 116, Short.MAX_VALUE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(cboNam, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnXem)
                    .addComponent(rdoTheoThang)
                    .addComponent(rdoTheoNam))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 340, Short.MAX_VALUE)
                .addContainerGap())
        );
    }// </editor-fold>                        
/*
    private void btnXemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXemActionPerformed

    }           if (rdoTheoThang.isSelected()) {
            loadDoanhThuTheoThang();
        } else {
            loadDoanhThuTheoNam();
        }
    }//GEN-LAST:event_btnXemActionPerformed
*/


    // End of variables declaration                   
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
