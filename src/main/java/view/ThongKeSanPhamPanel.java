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
import entity.ThongKeSanPham;

public class ThongKeSanPhamPanel extends JPanel {

    private ThongKeDAO thongKeDAO = new ThongKeDAO();
    private DefaultTableModel tableModel;

    private JTable tblSanPham;
    private JComboBox<String> cboNam;
    private JButton btnXem;
    private JRadioButton rdoTheoSoLuong;
    private JRadioButton rdoTheoDoanhThu;
    private ButtonGroup btnGroupKieu;
    private SimpleBarChartPanel chartPanel;

    public ThongKeSanPhamPanel() {
        initUI();
        initCustom();
    }

    private void initUI() {
        setLayout(new BorderLayout());

        // ====== Top filter ======
        JPanel pnlTop = new JPanel();
        JLabel lblNam = new JLabel("Năm:");
        cboNam = new JComboBox<>();
        btnXem = new JButton("Xem");

        rdoTheoSoLuong = new JRadioButton("Theo số lượng");
        rdoTheoDoanhThu = new JRadioButton("Theo doanh thu");

        btnGroupKieu = new ButtonGroup();
        btnGroupKieu.add(rdoTheoSoLuong);
        btnGroupKieu.add(rdoTheoDoanhThu);
        rdoTheoDoanhThu.setSelected(true);

        pnlTop.add(lblNam);
        pnlTop.add(cboNam);
        pnlTop.add(btnXem);
        pnlTop.add(rdoTheoSoLuong);
        pnlTop.add(rdoTheoDoanhThu);

        add(pnlTop, BorderLayout.NORTH);

        // ====== Bảng ======
        tblSanPham = new JTable();
        tblSanPham.setModel(new DefaultTableModel(
                new Object[][]{},
                new String[]{"STT", "Mã SP", "Tên sản phẩm", "Tổng SL bán", "Doanh thu"}
        ));
        JScrollPane scroll = new JScrollPane(tblSanPham);

        // ====== Biểu đồ ======
        chartPanel = new SimpleBarChartPanel();
        chartPanel.setTitle("Thống kê sản phẩm");

        JPanel pnlCenter = new JPanel(new BorderLayout());
        pnlCenter.add(scroll, BorderLayout.CENTER);
        pnlCenter.add(chartPanel, BorderLayout.SOUTH);
        chartPanel.setPreferredSize(new java.awt.Dimension(400, 250));

        add(pnlCenter, BorderLayout.CENTER);

        btnXem.addActionListener(e -> loadData());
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

        tableModel = (DefaultTableModel) tblSanPham.getModel();
        loadData();
    }

    private void loadData() {
        tableModel.setRowCount(0);
        int nam = Integer.parseInt(cboNam.getSelectedItem().toString());

        List<ThongKeSanPham> list = thongKeDAO.getThongKeSanPhamTheoNam(nam);
        int stt = 1;
        for (ThongKeSanPham sp : list) {
            tableModel.addRow(new Object[]{
                stt++,
                sp.getMaSanPham(),
                sp.getTenSanPham(),
                sp.getTongSoLuong(),
                sp.getDoanhThu()
            });
        }

        // Chuẩn bị dữ liệu cho biểu đồ
        int n = list.size();
        String[] labels = new String[n];
        double[] values = new double[n];

        boolean bySoLuong = rdoTheoSoLuong.isSelected();

        for (int i = 0; i < n; i++) {
            ThongKeSanPham sp = list.get(i);
            labels[i] = sp.getMaSanPham().trim(); // hoặc rút gọn tên
            values[i] = bySoLuong ? sp.getTongSoLuong() : sp.getDoanhThu();
        }

        if (bySoLuong) {
            chartPanel.setTitle("Top sản phẩm theo SỐ LƯỢNG - năm " + nam);
        } else {
            chartPanel.setTitle("Top sản phẩm theo DOANH THU - năm " + nam);
        }
        chartPanel.setData(labels, values);
    }

/*

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">                          
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        cboNam = new javax.swing.JComboBox<>();
        btnXem = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblSanPham = new javax.swing.JTable();

        jLabel1.setText("Năm:");

        cboNam.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "2024" }));

        btnXem.setText("Xem");
        btnXem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnXemActionPerformed(evt);
            }
        });

        tblSanPham.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "STT", "Mã SP", "Tên sản phẩm", "Tổng SL bán", "Doanh thu"
            }
        ));
        jScrollPane1.setViewportView(tblSanPham);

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
                        .addGap(0, 355, Short.MAX_VALUE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(cboNam, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnXem))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 340, Short.MAX_VALUE)
                .addContainerGap())
        );
    }// </editor-fold>                        

    private void btnXemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXemActionPerformed
        loadData();
    }//GEN-LAST:event_btnXemActionPerformed


    // Variables declaration - do not modify                     
    private javax.swing.JButton btnXem;
    private javax.swing.JComboBox<String> cboNam;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblSanPham;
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
