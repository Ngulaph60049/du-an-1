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
import entity.ThongKeNhanVien;

public class ThongKeNhanVienPanel extends JPanel {

    private ThongKeDAO thongKeDAO = new ThongKeDAO();
    private DefaultTableModel tableModel;

    private JTable tblNhanVien;
    private JComboBox<String> cboNam;
    private JButton btnXem;
    private JRadioButton rdoSoHoaDon;
    private JRadioButton rdoSoLuong;
    private JRadioButton rdoDoanhThu;
    private ButtonGroup btnGroupKieu;
    private SimpleBarChartPanel chartPanel;

    public ThongKeNhanVienPanel() {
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

        rdoSoHoaDon = new JRadioButton("Số hóa đơn");
        rdoSoLuong = new JRadioButton("Tổng SL bán");
        rdoDoanhThu = new JRadioButton("Tổng doanh thu");

        btnGroupKieu = new ButtonGroup();
        btnGroupKieu.add(rdoSoHoaDon);
        btnGroupKieu.add(rdoSoLuong);
        btnGroupKieu.add(rdoDoanhThu);

        // mặc định: theo doanh thu
        rdoDoanhThu.setSelected(true);

        pnlTop.add(lblNam);
        pnlTop.add(cboNam);
        pnlTop.add(btnXem);
        pnlTop.add(rdoSoHoaDon);
        pnlTop.add(rdoSoLuong);
        pnlTop.add(rdoDoanhThu);

        add(pnlTop, BorderLayout.NORTH);

        // ====== Bảng ======
        tblNhanVien = new JTable();
        tblNhanVien.setModel(new DefaultTableModel(
                new Object[][]{},
                new String[]{"STT", "Mã NV", "Tên nhân viên", "Số HĐ", "Tổng SL bán", "Tổng doanh thu"}
        ));
        JScrollPane scroll = new JScrollPane(tblNhanVien);

        // ====== Biểu đồ ======
        chartPanel = new SimpleBarChartPanel();
        chartPanel.setTitle("Thống kê hiệu suất nhân viên");

        JPanel pnlCenter = new JPanel(new BorderLayout());
        pnlCenter.add(scroll, BorderLayout.CENTER);
        pnlCenter.add(chartPanel, BorderLayout.SOUTH);
        chartPanel.setPreferredSize(new java.awt.Dimension(400, 250));

        add(pnlCenter, BorderLayout.CENTER);

        // ====== Sự kiện ======
        btnXem.addActionListener(e -> loadData());

        // nếu đổi radio thì cập nhật lại biểu đồ (không cần reload DB)
        rdoSoHoaDon.addActionListener(e -> updateChartOnly());
        
        rdoSoLuong.addActionListener(e -> updateChartOnly());
        rdoDoanhThu.addActionListener(e -> updateChartOnly());
    }

    private void initCustom() {
        int currentYear = Calendar.getInstance().get(Calendar.YEAR);
        DefaultComboBoxModel<String> modelNam = new DefaultComboBoxModel<>();
        for (int y = currentYear; y >= currentYear - 5; y--) {
            modelNam.addElement(String.valueOf(y));
        }
        cboNam.setModel(modelNam);
        cboNam.setSelectedItem(String.valueOf(currentYear));

        tableModel = (DefaultTableModel) tblNhanVien.getModel();

        loadData();
    }

    private List<ThongKeNhanVien> cachedList;  // lưu lại danh sách để đổi chart không cần query lại

    private void loadData() {
        tableModel.setRowCount(0);
        int nam = Integer.parseInt(cboNam.getSelectedItem().toString());

        cachedList = thongKeDAO.getThongKeNhanVienTheoNam(nam);
        int stt = 1;
        for (ThongKeNhanVien nv : cachedList) {
            tableModel.addRow(new Object[]{
                stt++,
                nv.getMaNhanVien(),
                nv.getTenNhanVien(),
                nv.getSoHoaDon(),
                nv.getTongSoLuongBan(),
                nv.getTongDoanhThu()
            });
        }
        updateChartOnly();
    }

    private void updateChartOnly() {
        if (cachedList == null || cachedList.isEmpty()) {
            chartPanel.setTitle("Không có dữ liệu nhân viên");
            chartPanel.setData(new String[0], new double[0]);
            return;
        }

        int nam = Integer.parseInt(cboNam.getSelectedItem().toString());
        int n = cachedList.size();
        String[] labels = new String[n];
        double[] values = new double[n];

        boolean byHoaDon = rdoSoHoaDon.isSelected();
        boolean bySoLuong = rdoSoLuong.isSelected();
        boolean byDoanhThu = rdoDoanhThu.isSelected();

        for (int i = 0; i < n; i++) {
            ThongKeNhanVien nv = cachedList.get(i);
            labels[i] = nv.getMaNhanVien().trim(); // nhãn là mã NV

            if (byHoaDon) {
                values[i] = nv.getSoHoaDon();
            } else if (bySoLuong) {
                values[i] = nv.getTongSoLuongBan();
            } else if (byDoanhThu) {
                values[i] = nv.getTongDoanhThu();
            }
        }

        String title;
        if (byHoaDon) {
            title = "Hiệu suất nhân viên theo SỐ HÓA ĐƠN - năm " + nam;
        } else if (bySoLuong) {
            title = "Hiệu suất nhân viên theo TỔNG SỐ LƯỢNG BÁN - năm " + nam;
        } else {
            title = "Hiệu suất nhân viên theo TỔNG DOANH THU - năm " + nam;
        }

        chartPanel.setTitle(title);
        chartPanel.setData(labels, values);
    }
}

/*
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">                          
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        cboNam = new javax.swing.JComboBox<>();
        btnXem = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblNhanVien = new javax.swing.JTable();

        jLabel1.setText("Năm:");

        cboNam.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "2024" }));

        btnXem.setText("Xem");
        btnXem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnXemActionPerformed(evt);
            }
        });

        tblNhanVien.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "STT", "Mã NV", "Tên nhân viên", "Số HĐ", "Tổng SL bán", "Tổng doanh thu"
            }
        ));
        jScrollPane1.setViewportView(tblNhanVien);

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
    private javax.swing.JTable tblNhanVien;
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

