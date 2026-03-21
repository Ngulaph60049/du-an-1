/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package view;

import controller.Controller_SanPham;
import dao.impl.ChatLieuDAO_Hoang;
import dao.impl.*;
import dao.impl.SanPhamChiTietDAOImpl_Hoang;
import dao.impl.SanPhamDAOImpl_Hoang;
import dao.impl.ThuongHieuDAO_Hoang;
import entity.ChatLieu_Hoang;
import entity.CongDung_Hoang;
import entity.KichCo_Hoang;
import entity.KieuDang_Hoang;
import entity.KieuKhoa_Hoang;
import entity.MauSac_Hoang;
import entity.NhanVien_Hoang;
import entity.SanPhamChiTiet_Hoang;
import entity.SanPham_Hoang;
import entity.ThuongHieu_Hoang;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Lenovo
 */
public class SanPham extends javax.swing.JPanel implements Controller_SanPham {

    SanPhamDAOImpl_Hoang repoSP = new SanPhamDAOImpl_Hoang();
    SanPhamChiTietDAOImpl_Hoang chiTietDAO = new SanPhamChiTietDAOImpl_Hoang();
    ThuongHieuDAO_Hoang thDAO = new ThuongHieuDAO_Hoang();
    ChatLieuDAO_Hoang clDAO = new ChatLieuDAO_Hoang();
    MauSacDAO_Hoang mauSacDAO = new dao.impl.MauSacDAO_Hoang();
    KichCoDAO_Hoang kichCoDAO = new dao.impl.KichCoDAO_Hoang();
    KieuDangDAO_Hoang kieuDangDAO = new dao.impl.KieuDangDAO_Hoang();
    KieuKhoaDAO_Hoang kieuKhoaDAO = new dao.impl.KieuKhoaDAO_Hoang();
    CongDungDAO_Hoang congDungDAO = new dao.impl.CongDungDAO_Hoang();

    /**
     * Creates new form NewJPanel
     */
    public SanPham() {
        initComponents();
        try {
            // Gọi các hàm đổ dữ liệu trong khối try-catch
            this.fillComboBoxes();
            this.fillToTable();
        } catch (Exception e) {
            e.printStackTrace(); // In lỗi ra console
            javax.swing.JOptionPane.showMessageDialog(this, "Lỗi khởi tạo: " + e.getMessage());
        }
        this.fillComboBoxesChiTiet();
        this.fillToTableChiTiet();
        this.initFilter();
    }

    private void fillComboBoxes() {
        // Load Thương hiệu
        DefaultComboBoxModel modelTH = (DefaultComboBoxModel) cboThuongHieu.getModel();
        modelTH.removeAllElements();
        List<ThuongHieu_Hoang> listTH = thDAO.selectAll();
        for (ThuongHieu_Hoang th : listTH) {
            modelTH.addElement(th);
        }

        // Load Chất liệu
        DefaultComboBoxModel modelCL = (DefaultComboBoxModel) cboChatLieu.getModel();
        modelCL.removeAllElements();
        List<ChatLieu_Hoang> listCL = clDAO.selectAll();
        for (ChatLieu_Hoang cl : listCL) {
            modelCL.addElement(cl);
        }
    }

    private void fillComboBoxesChiTiet() {
        DefaultComboBoxModel modelMau = (DefaultComboBoxModel) cboMauSac.getModel();
        modelMau.removeAllElements();
        for (entity.MauSac_Hoang item : mauSacDAO.selectAll()) {
            modelMau.addElement(item);
        }
        DefaultComboBoxModel modelKC = (DefaultComboBoxModel) cboKichCo.getModel();
        modelKC.removeAllElements();
        for (entity.KichCo_Hoang item : kichCoDAO.selectAll()) {
            modelKC.addElement(item);
        }
        DefaultComboBoxModel modelKD = (DefaultComboBoxModel) cboKieuDang.getModel();
        modelKD.removeAllElements();
        for (entity.KieuDang_Hoang item : kieuDangDAO.selectAll()) {
            modelKD.addElement(item);
        }
        DefaultComboBoxModel modelKK = (DefaultComboBoxModel) cboKieuKhoa.getModel();
        modelKK.removeAllElements();
        for (entity.KieuKhoa_Hoang item : kieuKhoaDAO.selectAll()) {
            modelKK.addElement(item);
        }
        DefaultComboBoxModel modelCD = (DefaultComboBoxModel) cboCongDung.getModel();
        modelCD.removeAllElements();
        for (entity.CongDung_Hoang item : congDungDAO.selectAll()) {
            modelCD.addElement(item);
        }
        cboMauSac.setSelectedIndex(-1);
        cboKichCo.setSelectedIndex(-1);
        cboKieuDang.setSelectedIndex(-1);
        cboKieuKhoa.setSelectedIndex(-1);
        cboCongDung.setSelectedIndex(-1);
    }
    // Gọi hàm này trong Constructor: public SanPham() { ... this.initFilter(); ... }
    private void initFilter() {
        // Đổ dữ liệu vào ComboBox Lọc
        DefaultComboBoxModel model = (DefaultComboBoxModel) cboLocThuongHieu.getModel();
        model.removeAllElements();
        
        // Thêm mục mặc định
        model.addElement("Tất cả");
        
        // Thêm danh sách thương hiệu từ DB
        List<entity.ThuongHieu_Hoang> listTH = thDAO.selectAll();
        for (entity.ThuongHieu_Hoang th : listTH) {
            model.addElement(th); // Add Object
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

        jTabbedPane1 = new javax.swing.JTabbedPane();
        jPanel1 = new javax.swing.JPanel();
        jPanel9 = new javax.swing.JPanel();
        jPanel10 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblSanPham = new javax.swing.JTable();
        cboLocThuongHieu = new javax.swing.JComboBox<>();
        jLabel4 = new javax.swing.JLabel();
        txtTimKiem = new javax.swing.JTextField();
        txtMaSanPham = new javax.swing.JTextField();
        txtTenSanPham = new javax.swing.JTextField();
        txtDonGia = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        btnUpdate = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
        btnInsert = new javax.swing.JButton();
        cboThuongHieu = new javax.swing.JComboBox<>();
        jLabel8 = new javax.swing.JLabel();
        cboChatLieu = new javax.swing.JComboBox<>();
        jPanel2 = new javax.swing.JPanel();
        jPanel11 = new javax.swing.JPanel();
        jPanel12 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblChiTietSanPham = new javax.swing.JTable();
        txtMaVach = new javax.swing.JTextField();
        txtSoLuongTon = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        btnUpdateChiTiet = new javax.swing.JButton();
        btnDeleteChiTiet = new javax.swing.JButton();
        btnInsertChiTiet = new javax.swing.JButton();
        jLabel13 = new javax.swing.JLabel();
        cboCongDung = new javax.swing.JComboBox<>();
        jLabel14 = new javax.swing.JLabel();
        cboKieuDang = new javax.swing.JComboBox<>();
        cboKieuKhoa = new javax.swing.JComboBox<>();
        cboKichCo = new javax.swing.JComboBox<>();
        jLabel15 = new javax.swing.JLabel();
        txtMaSP = new javax.swing.JTextField();
        jLabel16 = new javax.swing.JLabel();
        txtMaBienThe = new javax.swing.JTextField();
        cboMauSac = new javax.swing.JComboBox<>();

        setLayout(new java.awt.BorderLayout());

        jTabbedPane1.setPreferredSize(new java.awt.Dimension(1146, 635));

        jPanel10.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(153, 153, 153)), "Quản lý sản phẩm", javax.swing.border.TitledBorder.LEFT, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 12), new java.awt.Color(0, 153, 153))); // NOI18N

        tblSanPham.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Mã ", "Tên", "Thương hiệu", "Chất liệu", "Đơn giá"
            }
        ));
        tblSanPham.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblSanPhamMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblSanPham);

        cboLocThuongHieu.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cboLocThuongHieu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboLocThuongHieuActionPerformed(evt);
            }
        });

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        jLabel4.setText("Tìm kiếm :");

        txtTimKiem.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtTimKiemKeyReleased(evt);
            }
        });

        javax.swing.GroupLayout jPanel10Layout = new javax.swing.GroupLayout(jPanel10);
        jPanel10.setLayout(jPanel10Layout);
        jPanel10Layout.setHorizontalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel10Layout.createSequentialGroup()
                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel10Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 711, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel10Layout.createSequentialGroup()
                        .addGap(34, 34, 34)
                        .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 89, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, 189, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(cboLocThuongHieu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(17, Short.MAX_VALUE))
        );
        jPanel10Layout.setVerticalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel10Layout.createSequentialGroup()
                .addGap(49, 49, 49)
                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cboLocThuongHieu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4)
                    .addComponent(txtTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 202, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(186, Short.MAX_VALUE))
        );

        jLabel1.setText("Mã sản phẩm:");

        jLabel3.setText("Tên sản phẩm:");

        jLabel5.setText("Thương hiệu:");

        jLabel6.setText("Đơn giá:");

        btnUpdate.setBackground(new java.awt.Color(255, 153, 0));
        btnUpdate.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnUpdate.setForeground(new java.awt.Color(255, 255, 255));
        btnUpdate.setText("Cập nhật");
        btnUpdate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUpdateActionPerformed(evt);
            }
        });

        btnDelete.setBackground(new java.awt.Color(255, 153, 0));
        btnDelete.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnDelete.setForeground(new java.awt.Color(255, 255, 255));
        btnDelete.setText("Xóa");
        btnDelete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeleteActionPerformed(evt);
            }
        });

        btnInsert.setBackground(new java.awt.Color(255, 153, 0));
        btnInsert.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnInsert.setForeground(new java.awt.Color(255, 255, 255));
        btnInsert.setText("Thêm");
        btnInsert.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnInsertActionPerformed(evt);
            }
        });

        jLabel8.setText("Chất liệu:");

        javax.swing.GroupLayout jPanel9Layout = new javax.swing.GroupLayout(jPanel9);
        jPanel9.setLayout(jPanel9Layout);
        jPanel9Layout.setHorizontalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel9Layout.createSequentialGroup()
                .addContainerGap(779, Short.MAX_VALUE)
                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel9Layout.createSequentialGroup()
                        .addComponent(btnUpdate, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel9Layout.createSequentialGroup()
                        .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel5)
                            .addComponent(jLabel6)
                            .addComponent(jLabel8))
                        .addGap(34, 34, 34)
                        .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtDonGia)
                            .addComponent(cboThuongHieu, 0, 189, Short.MAX_VALUE)
                            .addComponent(cboChatLieu, 0, 189, Short.MAX_VALUE)))
                    .addGroup(jPanel9Layout.createSequentialGroup()
                        .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtTenSanPham, javax.swing.GroupLayout.PREFERRED_SIZE, 189, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtMaSanPham, javax.swing.GroupLayout.PREFERRED_SIZE, 189, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(27, 27, 27))
                    .addComponent(btnInsert, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(28, 28, 28))
            .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel9Layout.createSequentialGroup()
                    .addContainerGap()
                    .addComponent(jPanel10, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(386, Short.MAX_VALUE)))
        );
        jPanel9Layout.setVerticalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel9Layout.createSequentialGroup()
                .addGap(109, 109, 109)
                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(txtMaSanPham, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtTenSanPham, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(28, 28, 28)
                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(cboThuongHieu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(23, 23, 23)
                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(cboChatLieu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(21, 21, 21)
                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtDonGia, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel6))
                .addGap(37, 37, 37)
                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnUpdate, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnInsert, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(116, Short.MAX_VALUE))
            .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel9Layout.createSequentialGroup()
                    .addGap(5, 5, 5)
                    .addComponent(jPanel10, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(126, Short.MAX_VALUE)))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jPanel9, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel9, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        jTabbedPane1.addTab("Sản phẩm", jPanel1);

        jPanel12.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(153, 153, 153)), "Quản lý sản phẩm", javax.swing.border.TitledBorder.LEFT, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 12), new java.awt.Color(0, 153, 153))); // NOI18N

        tblChiTietSanPham.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null}
            },
            new String [] {
                "Mã biến thể", "Mã sản phẩm", "Số lượng tồn", "Kích cỡ", "Màu sắc", "Kiểu dáng", "Kiểu khóa", "Công dụng", "Mã vạch"
            }
        ));
        tblChiTietSanPham.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblChiTietSanPhamMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(tblChiTietSanPham);

        javax.swing.GroupLayout jPanel12Layout = new javax.swing.GroupLayout(jPanel12);
        jPanel12.setLayout(jPanel12Layout);
        jPanel12Layout.setHorizontalGroup(
            jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel12Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 694, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(20, Short.MAX_VALUE))
        );
        jPanel12Layout.setVerticalGroup(
            jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel12Layout.createSequentialGroup()
                .addGap(49, 49, 49)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 289, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(189, Short.MAX_VALUE))
        );

        jLabel2.setText("Mã sản phẩm");

        jLabel9.setText("Mã biến thể");

        jLabel10.setText("Kích cỡ:");

        jLabel11.setText("màu sắc:");

        jLabel12.setText("Kiểu khóa:");

        btnUpdateChiTiet.setBackground(new java.awt.Color(255, 153, 0));
        btnUpdateChiTiet.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnUpdateChiTiet.setForeground(new java.awt.Color(255, 255, 255));
        btnUpdateChiTiet.setText("Cập nhật");
        btnUpdateChiTiet.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUpdateChiTietActionPerformed(evt);
            }
        });

        btnDeleteChiTiet.setBackground(new java.awt.Color(255, 153, 0));
        btnDeleteChiTiet.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnDeleteChiTiet.setForeground(new java.awt.Color(255, 255, 255));
        btnDeleteChiTiet.setText("Xóa");
        btnDeleteChiTiet.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeleteChiTietActionPerformed(evt);
            }
        });

        btnInsertChiTiet.setBackground(new java.awt.Color(255, 153, 0));
        btnInsertChiTiet.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnInsertChiTiet.setForeground(new java.awt.Color(255, 255, 255));
        btnInsertChiTiet.setText("Thêm");
        btnInsertChiTiet.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnInsertChiTietActionPerformed(evt);
            }
        });

        jLabel13.setText("Công dụng/Tính năng");

        cboCongDung.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboCongDungActionPerformed(evt);
            }
        });

        jLabel14.setText("Kiểu dáng:");

        cboKieuDang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboKieuDangActionPerformed(evt);
            }
        });

        cboKieuKhoa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboKieuKhoaActionPerformed(evt);
            }
        });

        cboKichCo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboKichCoActionPerformed(evt);
            }
        });

        jLabel15.setText("Mã vạch");

        jLabel16.setText("Số lượng tồn");

        cboMauSac.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboMauSacActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel11Layout = new javax.swing.GroupLayout(jPanel11);
        jPanel11.setLayout(jPanel11Layout);
        jPanel11Layout.setHorizontalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel11Layout.createSequentialGroup()
                .addContainerGap(10, Short.MAX_VALUE)
                .addComponent(jPanel12, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(28, 28, 28)
                .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel11Layout.createSequentialGroup()
                        .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel11Layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 2, Short.MAX_VALUE)
                                .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel11Layout.createSequentialGroup()
                                        .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel11)
                                            .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(jLabel12)
                                            .addComponent(jLabel13)
                                            .addComponent(jLabel14)
                                            .addComponent(jLabel16, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGap(18, 18, 18))
                                    .addGroup(jPanel11Layout.createSequentialGroup()
                                        .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(jLabel2))
                                        .addGap(48, 48, 48))))
                            .addGroup(jPanel11Layout.createSequentialGroup()
                                .addComponent(jLabel15)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                        .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtMaSP)
                            .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(txtMaVach)
                                    .addComponent(cboCongDung, 0, 189, Short.MAX_VALUE)
                                    .addComponent(cboKieuDang, 0, 189, Short.MAX_VALUE)
                                    .addComponent(cboKieuKhoa, 0, 189, Short.MAX_VALUE)
                                    .addComponent(cboKichCo, 0, 189, Short.MAX_VALUE)
                                    .addComponent(cboMauSac, 0, 189, Short.MAX_VALUE))
                                .addComponent(txtSoLuongTon, javax.swing.GroupLayout.PREFERRED_SIZE, 189, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(txtMaBienThe, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 189, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel11Layout.createSequentialGroup()
                        .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(btnInsertChiTiet, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel11Layout.createSequentialGroup()
                                .addComponent(btnUpdateChiTiet, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btnDeleteChiTiet, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addGap(20, 20, 20))
        );
        jPanel11Layout.setVerticalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel11Layout.createSequentialGroup()
                .addGap(40, 40, 40)
                .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtMaSP, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2))
                .addGap(18, 18, 18)
                .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel9)
                    .addComponent(txtMaBienThe, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(16, 16, 16)
                .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel16)
                    .addComponent(txtSoLuongTon, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel10)
                    .addComponent(cboKichCo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel11Layout.createSequentialGroup()
                        .addGap(21, 21, 21)
                        .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel11)
                            .addComponent(cboMauSac, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel11Layout.createSequentialGroup()
                        .addGap(58, 58, 58)
                        .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel14)
                            .addComponent(cboKieuDang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(21, 21, 21)
                        .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel12)
                            .addComponent(cboKieuKhoa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(24, 24, 24)
                        .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel13)
                            .addComponent(cboCongDung, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(18, 18, 18)
                .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtMaVach, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel15))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 9, Short.MAX_VALUE)
                .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnUpdateChiTiet, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnDeleteChiTiet, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnInsertChiTiet, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(91, 91, 91))
            .addGroup(jPanel11Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel12, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(jPanel11, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        jTabbedPane1.addTab("Chi tiết Sản phẩm", jPanel2);

        add(jTabbedPane1, java.awt.BorderLayout.PAGE_START);
    }// </editor-fold>//GEN-END:initComponents

    private void btnInsertActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnInsertActionPerformed
        this.create();
        this.fillToTable();
    }//GEN-LAST:event_btnInsertActionPerformed

    private void btnInsertChiTietActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnInsertChiTietActionPerformed
        this.createChiTiet();
        this.fillToTableChiTiet();
    }//GEN-LAST:event_btnInsertChiTietActionPerformed

    private void cboCongDungActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboCongDungActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cboCongDungActionPerformed

    private void cboKieuDangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboKieuDangActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cboKieuDangActionPerformed

    private void cboKieuKhoaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboKieuKhoaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cboKieuKhoaActionPerformed

    private void cboKichCoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboKichCoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cboKichCoActionPerformed

    private void tblSanPhamMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblSanPhamMouseClicked
        this.edit();
    }//GEN-LAST:event_tblSanPhamMouseClicked

    private void btnUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateActionPerformed
        this.update();
        this.fillToTable();
    }//GEN-LAST:event_btnUpdateActionPerformed

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed
        this.delete();
        this.fillToTable();
    }//GEN-LAST:event_btnDeleteActionPerformed

    private void tblChiTietSanPhamMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblChiTietSanPhamMouseClicked
        this.editChiTiet();
    }//GEN-LAST:event_tblChiTietSanPhamMouseClicked

    private void btnUpdateChiTietActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateChiTietActionPerformed
        this.updateChiTiet();
        this.fillToTableChiTiet();
    }//GEN-LAST:event_btnUpdateChiTietActionPerformed

    private void btnDeleteChiTietActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteChiTietActionPerformed
        this.deleteChiTiet();
        this.fillToTableChiTiet();
    }//GEN-LAST:event_btnDeleteChiTietActionPerformed

    private void cboMauSacActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboMauSacActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cboMauSacActionPerformed

    private void txtTimKiemKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtTimKiemKeyReleased
        this.searchAndFilter();
    }//GEN-LAST:event_txtTimKiemKeyReleased

    private void cboLocThuongHieuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboLocThuongHieuActionPerformed
        this.searchAndFilter(); 
    }//GEN-LAST:event_cboLocThuongHieuActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnDeleteChiTiet;
    private javax.swing.JButton btnInsert;
    private javax.swing.JButton btnInsertChiTiet;
    private javax.swing.JButton btnUpdate;
    private javax.swing.JButton btnUpdateChiTiet;
    private javax.swing.JComboBox<Object> cboChatLieu;
    private javax.swing.JComboBox<Object> cboCongDung;
    private javax.swing.JComboBox<Object> cboKichCo;
    private javax.swing.JComboBox<Object> cboKieuDang;
    private javax.swing.JComboBox<Object> cboKieuKhoa;
    private javax.swing.JComboBox<String> cboLocThuongHieu;
    private javax.swing.JComboBox<Object> cboMauSac;
    private javax.swing.JComboBox<Object> cboThuongHieu;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JPanel jPanel12;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JTable tblChiTietSanPham;
    private javax.swing.JTable tblSanPham;
    private javax.swing.JTextField txtDonGia;
    private javax.swing.JTextField txtMaBienThe;
    private javax.swing.JTextField txtMaSP;
    private javax.swing.JTextField txtMaSanPham;
    private javax.swing.JTextField txtMaVach;
    private javax.swing.JTextField txtSoLuongTon;
    private javax.swing.JTextField txtTenSanPham;
    private javax.swing.JTextField txtTimKiem;
    // End of variables declaration//GEN-END:variables

    @Override
    public void open() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void setForm(entity.SanPham_Hoang sp) {
        if (sp == null) {
            txtMaSanPham.setText("");
            txtTenSanPham.setText("");
            cboThuongHieu.setSelectedIndex(-1);
            cboChatLieu.setSelectedIndex(-1);
            txtDonGia.setText("0");
            return;
        }

        txtMaSanPham.setText(sp.getMaSanPham());
        txtTenSanPham.setText(sp.getTenSanPham());


        if (sp.getGiaBanLe() != null) {
            txtDonGia.setText(formatTien(sp.getGiaBanLe()));
        } else {
            txtDonGia.setText("0");
        }

        String maTHCanTim = sp.getMaThuongHieu();
        if (maTHCanTim != null) {
            int soLuongItem = cboThuongHieu.getItemCount();
            for (int i = 0; i < soLuongItem; i++) {
                Object item = cboThuongHieu.getItemAt(i);
                if (item instanceof entity.ThuongHieu_Hoang) {
                    entity.ThuongHieu_Hoang th = (entity.ThuongHieu_Hoang) item;
                    if (th.getMaThuongHieu().equals(maTHCanTim)) {
                        cboThuongHieu.setSelectedIndex(i);
                        break;
                    }
                }
            }
        } else {
            cboThuongHieu.setSelectedIndex(-1);
        }

        // 4. Xử lý ComboBox CHẤT LIỆU (Tương tự)
        String maCLCanTim = sp.getMaChatLieu();
        if (maCLCanTim != null) {
            int soLuongItem = cboChatLieu.getItemCount();
            for (int i = 0; i < soLuongItem; i++) {
                Object item = cboChatLieu.getItemAt(i);
                if (item instanceof entity.ChatLieu_Hoang) {
                    entity.ChatLieu_Hoang cl = (entity.ChatLieu_Hoang) item;
                    if (cl.getMaChatLieu().equals(maCLCanTim)) {
                        cboChatLieu.setSelectedIndex(i);
                        break;
                    }
                }
            }
        } else {
            cboChatLieu.setSelectedIndex(-1);
        }
    }

    @Override
    public entity.SanPham_Hoang getForm() {
        // 1. Lấy dữ liệu thô từ Form
        String maSP = txtMaSanPham.getText().trim();
        String tenSP = txtTenSanPham.getText().trim();
        String giaText = txtDonGia.getText().trim();

        // 2. Validate cơ bản
        if (maSP.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập Mã sản phẩm!");
            txtMaSanPham.requestFocus();
            return null;
        }
        if (tenSP.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập Tên sản phẩm!");
            txtTenSanPham.requestFocus();
            return null;
        }

        // 3. Lấy Object từ ComboBox
        entity.ThuongHieu_Hoang thSelected = (entity.ThuongHieu_Hoang) cboThuongHieu.getSelectedItem();
        entity.ChatLieu_Hoang clSelected = (entity.ChatLieu_Hoang) cboChatLieu.getSelectedItem();

        if (thSelected == null) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn Thương hiệu!");
            cboThuongHieu.requestFocus();
            return null;
        }
        if (clSelected == null) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn Chất liệu!");
            cboChatLieu.requestFocus();
            return null;
        }

        // 4. Xử lý đơn giá (QUAN TRỌNG)
        java.math.BigDecimal giaBanLe = java.math.BigDecimal.ZERO;
        if (!giaText.isEmpty()) {
            try {
                // Xóa dấu chấm phân cách hàng nghìn (VD: "100.000" -> "100000")
                // Thay dấu phẩy thành dấu chấm thập phân (VD: "10,5" -> "10.5")
                String giaClean = giaText.replace(".", "").replace(",", ".");

                giaBanLe = new java.math.BigDecimal(giaClean);

                if (giaBanLe.compareTo(java.math.BigDecimal.ZERO) < 0) {
                    JOptionPane.showMessageDialog(this, "Đơn giá phải lớn hơn hoặc bằng 0!");
                    txtDonGia.requestFocus();
                    return null;
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Đơn giá không hợp lệ! Vui lòng nhập số.");
                txtDonGia.requestFocus();
                return null;
            }
        }

        // 5. Tạo đối tượng trả về
        entity.SanPham_Hoang sp = new entity.SanPham_Hoang();
        sp.setMaSanPham(maSP);
        sp.setTenSanPham(tenSP);
        sp.setGiaBanLe(giaBanLe);
        sp.setMaThuongHieu(thSelected.getMaThuongHieu());
        sp.setMaChatLieu(clSelected.getMaChatLieu());

        return sp;
    }

    @Override
    public void fillToTable() {
        // 1. Lấy model bảng và xóa dữ liệu cũ
        javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) tblSanPham.getModel();
        model.setRowCount(0);

        try {
            // 2. Lấy danh sách sản phẩm
            java.util.List<entity.SanPham_Hoang> list = repoSP.findAll();
            
            // Lấy trước danh sách Thương hiệu và Chất liệu để tra cứu (Tối ưu hiệu năng)
            java.util.List<entity.ThuongHieu_Hoang> listTH = thDAO.selectAll();
            java.util.List<entity.ChatLieu_Hoang> listCL = clDAO.selectAll();

            if (list == null || list.isEmpty()) {
                return;
            }

            // 3. Duyệt danh sách và thêm vào bảng
            for (entity.SanPham_Hoang sp : list) {
                // --- Tìm Tên Thương Hiệu theo Mã ---
                String tenThuongHieu = sp.getMaThuongHieu(); // Mặc định là mã nếu không tìm thấy
                for (entity.ThuongHieu_Hoang th : listTH) {
                    if (th.getMaThuongHieu().equals(sp.getMaThuongHieu())) {
                        tenThuongHieu = th.getTenThuongHieu();
                        break;
                    }
                }

                // --- Tìm Tên Chất Liệu theo Mã ---
                String tenChatLieu = sp.getMaChatLieu(); // Mặc định là mã
                for (entity.ChatLieu_Hoang cl : listCL) {
                    if (cl.getMaChatLieu().equals(sp.getMaChatLieu())) {
                        tenChatLieu = cl.getTenChatLieu();
                        break;
                    }
                }

                // Format tiền
                String giaHienThi = formatTien(sp.getGiaBanLe());

                // Thêm vào bảng (Dùng tên thay vì mã)
                model.addRow(new Object[]{
                    sp.getMaSanPham(),
                    sp.getTenSanPham(),
                    tenThuongHieu, // Hiển thị Tên
                    tenChatLieu,   // Hiển thị Tên
                    giaHienThi
                });
            }

            // 4. Chọn hàng đầu tiên
            if (model.getRowCount() > 0) {
                tblSanPham.setRowSelectionInterval(0, 0);
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    // --- BẠN CẦN CÓ HÀM NÀY Ở CUỐI FILE ĐỂ FILLTOTABLE GỌI ĐƯỢC ---
    private String formatTien(java.math.BigDecimal tien) {
        if (tien == null) {
            return "0";
        }
        java.text.NumberFormat nf = java.text.NumberFormat.getInstance(new java.util.Locale("vi", "VN"));
        return nf.format(tien);
    }

   @Override
    public void edit() {
        try {
            // 1. Kiểm tra dòng được chọn
            int row = tblSanPham.getSelectedRow();
            if (row < 0) {
                return; // Không làm gì nếu chưa chọn
            }

            // 2. Lấy Mã Sản Phẩm từ cột 0
            Object val = tblSanPham.getValueAt(row, 0);
            if (val == null) return;
            String maSP = val.toString();

            // 3. Load dữ liệu lên Form Sản Phẩm (Master)
            entity.SanPham_Hoang sp = repoSP.findById(maSP);
            if (sp != null) {
                setForm(sp); // Hàm setForm của bảng Sản phẩm
            }

            // ==========================================================
            // 4. [QUAN TRỌNG] KÍCH HOẠT TÍNH NĂNG MASTER-DETAIL
            // ==========================================================
            
            // A. Gọi hàm lọc bảng chi tiết (Hàm bạn vừa viết lúc nãy)
            this.fillToTableChiTietByMaSP(maSP);

            // B. Tự động điền Mã SP sang ô nhập liệu bên Tab Chi Tiết
            // (Giúp người dùng không phải gõ lại mã khi muốn thêm biến thể mới)
            if (txtMaSP != null) {
                txtMaSP.setText(maSP);
            }

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Lỗi khi lấy thông tin: " + ex.getMessage());
        }
    }

    @Override
    public void create() {
        entity.SanPham_Hoang sp = getForm();
        if (sp == null) {
            return;
        }

        try {
            if (repoSP.isMaSanPhamTonTai(sp.getMaSanPham())) {
                JOptionPane.showMessageDialog(this, "Mã sản phẩm đã tồn tại. Vui lòng chọn mã khác.");
                return;
            }
            repoSP.create(sp);
            fillToTable();
            JOptionPane.showMessageDialog(this, "Tạo sản phẩm thành công.");
            clear(); // nếu có phương thức clear để reset form
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    @Override
    public void update() {
        entity.SanPham_Hoang sp = getForm();
        if (sp == null) {
            return;
        }

        try {
            if (!repoSP.isMaSanPhamTonTai(sp.getMaSanPham())) {
                JOptionPane.showMessageDialog(this, "Sản phẩm không tồn tại, không thể cập nhật.");
                return;
            }
            repoSP.update(sp);
            fillToTable();
            JOptionPane.showMessageDialog(this, "Cập nhật sản phẩm thành công.");
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    @Override
    public void delete() {
        int row = tblSanPham.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn sản phẩm cần xóa.");
            return;
        }

        String maSP = tblSanPham.getValueAt(row, 0).toString(); // Đảm bảo cột 0 là Mã

        if (JOptionPane.showConfirmDialog(this, "Xóa sản phẩm " + maSP + "?", "Xác nhận", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            try {
                repoSP.deleteById(maSP);
                fillToTable();
                clear();
                JOptionPane.showMessageDialog(this, "Xóa thành công!");
            } catch (Exception ex) {
                // Lỗi này thường do sản phẩm đã có trong Chi Tiết SP hoặc Hóa Đơn
                if (ex.getMessage().contains("REFERENCE") || ex.getMessage().contains("constraint")) {
                    JOptionPane.showMessageDialog(this, "Không thể xóa: Sản phẩm này đang có dữ liệu chi tiết hoặc đã bán.");
                } else {
                    ex.printStackTrace();
                }
            }
        }
    }

    @Override
    public void clear() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void setEditable(boolean editable
    ) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void checkAll() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void uncheckAll() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void deleteCheckedItems() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void moveFirst() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void movePrevious() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void moveNext() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void moveLast() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void moveTo(int rowIndex
    ) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

// ==============================================================================
    // KHỐI XỬ LÝ CHI TIẾT SẢN PHẨM (BIẾN THỂ) - FULL CODE (ĐÃ UPDATE THEO ENTITY)
    // ==============================================================================

    // 1. Lấy dữ liệu từ Form (GUI -> Object)
    public entity.SanPhamChiTiet_Hoang getFormChiTiet() {
        try {
            // Lấy text fields
            String maBienThe = txtMaBienThe.getText().trim();
            String maSP = txtMaSP.getText().trim(); // Đã dùng txtMaSP
            String soLuongStr = txtSoLuongTon.getText().trim();
            String maVach = txtMaVach.getText().trim();

            // Validate cơ bản
            if (maBienThe.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Chưa nhập mã biến thể!");
                return null;
            }
            if (maSP.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Chưa có mã sản phẩm (Vui lòng chọn SP bên tab Sản phẩm)!");
                return null;
            }
            if (soLuongStr.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Chưa nhập số lượng tồn!");
                return null;
            }

            // Lấy Object từ ComboBox (Ép kiểu về Entity tương ứng)
            entity.MauSac_Hoang mau = (entity.MauSac_Hoang) cboMauSac.getSelectedItem();
            entity.KichCo_Hoang kc = (entity.KichCo_Hoang) cboKichCo.getSelectedItem();
            entity.KieuDang_Hoang kd = (entity.KieuDang_Hoang) cboKieuDang.getSelectedItem();
            entity.KieuKhoa_Hoang kk = (entity.KieuKhoa_Hoang) cboKieuKhoa.getSelectedItem();
            entity.CongDung_Hoang cd = (entity.CongDung_Hoang) cboCongDung.getSelectedItem();

            // Validate chọn ComboBox
            if (mau == null || kc == null || kd == null || kk == null || cd == null) {
                JOptionPane.showMessageDialog(this, "Vui lòng chọn đầy đủ thuộc tính (Màu, Size, Kiểu...)!");
                return null;
            }

            // Tạo Object
            entity.SanPhamChiTiet_Hoang spct = new entity.SanPhamChiTiet_Hoang();
            spct.setMaSanPhamChiTiet(maBienThe);
            spct.setMaSanPham(maSP);
            spct.setSoLuongTon(Integer.parseInt(soLuongStr));
            spct.setMaVach(maVach);

            // Set Mã từ Object ComboBox (Dùng getter chuẩn theo Entity bạn gửi)
            spct.setMaMau(mau.getMaMau());          // Entity MauSac dùng getMaMau()
            spct.setMaKichCo(kc.getMaKichCo());     // Entity KichCo dùng getMaKichCo()
            spct.setMaKieuDang(kd.getMaKieuDang()); // Entity KieuDang dùng getMaKieuDang()
            spct.setMaKieuKhoa(kk.getMaKieuKhoa()); // Entity KieuKhoa dùng getMaKieuKhoa()
            spct.setMaCongDung(cd.getMaCongDung()); // Entity CongDung dùng getMaCongDung()

            return spct;

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Số lượng tồn phải là số nguyên!");
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    // 2. Hiển thị dữ liệu lên Form (Object -> GUI)
    public void setFormChiTiet(entity.SanPhamChiTiet_Hoang spct) {
        if (spct == null) {
            // Reset form nếu null
            txtMaBienThe.setText("");
            txtMaSP.setText(""); // Reset txtMaSP
            txtSoLuongTon.setText("0");
            txtMaVach.setText("");
            cboMauSac.setSelectedIndex(-1);
            cboKichCo.setSelectedIndex(-1);
            cboKieuDang.setSelectedIndex(-1);
            cboKieuKhoa.setSelectedIndex(-1);
            cboCongDung.setSelectedIndex(-1);
            return;
        }

        // Set các TextField
        txtMaBienThe.setText(spct.getMaSanPhamChiTiet());
        
        // Hiển thị Mã Sản Phẩm
        if (spct.getMaSanPham() != null) {
            txtMaSP.setText(spct.getMaSanPham());
        }
        
        txtSoLuongTon.setText(String.valueOf(spct.getSoLuongTon()));
        txtMaVach.setText(spct.getMaVach());

        // --- CHỌN LẠI COMBOBOX (Thêm .trim() để xử lý lỗi khoảng trắng SQL) ---
        
        // 1. Màu Sắc
        String maMauCT = spct.getMaMau();
        if (maMauCT != null) {
            for (int i = 0; i < cboMauSac.getItemCount(); i++) {
                Object item = cboMauSac.getItemAt(i);
                if (item instanceof entity.MauSac_Hoang) {
                    entity.MauSac_Hoang ms = (entity.MauSac_Hoang) item;
                    // So sánh: Dùng getMaMau() để khớp Entity
                    if (ms.getMaMau().trim().equalsIgnoreCase(maMauCT.trim())) {
                        cboMauSac.setSelectedIndex(i);
                        break;
                    }
                }
            }
        }

        // 2. Kích Cỡ
        String maKC_CT = spct.getMaKichCo();
        if (maKC_CT != null) {
            for (int i = 0; i < cboKichCo.getItemCount(); i++) {
                Object item = cboKichCo.getItemAt(i);
                if (item instanceof entity.KichCo_Hoang) {
                    entity.KichCo_Hoang kc = (entity.KichCo_Hoang) item;
                    if (kc.getMaKichCo().trim().equalsIgnoreCase(maKC_CT.trim())) {
                        cboKichCo.setSelectedIndex(i);
                        break;
                    }
                }
            }
        }

        // 3. Kiểu Dáng
        String maKD_CT = spct.getMaKieuDang();
        if (maKD_CT != null) {
            for (int i = 0; i < cboKieuDang.getItemCount(); i++) {
                Object item = cboKieuDang.getItemAt(i);
                if (item instanceof entity.KieuDang_Hoang) {
                    entity.KieuDang_Hoang kd = (entity.KieuDang_Hoang) item;
                    if (kd.getMaKieuDang().trim().equalsIgnoreCase(maKD_CT.trim())) {
                        cboKieuDang.setSelectedIndex(i);
                        break;
                    }
                }
            }
        }

        // 4. Kiểu Khóa
        String maKK_CT = spct.getMaKieuKhoa();
        if (maKK_CT != null) {
            for (int i = 0; i < cboKieuKhoa.getItemCount(); i++) {
                Object item = cboKieuKhoa.getItemAt(i);
                if (item instanceof entity.KieuKhoa_Hoang) {
                    entity.KieuKhoa_Hoang kk = (entity.KieuKhoa_Hoang) item;
                    if (kk.getMaKieuKhoa().trim().equalsIgnoreCase(maKK_CT.trim())) {
                        cboKieuKhoa.setSelectedIndex(i);
                        break;
                    }
                }
            }
        }

        // 5. Công Dụng
        String maCD_CT = spct.getMaCongDung();
        if (maCD_CT != null) {
            for (int i = 0; i < cboCongDung.getItemCount(); i++) {
                Object item = cboCongDung.getItemAt(i);
                if (item instanceof entity.CongDung_Hoang) {
                    entity.CongDung_Hoang cd = (entity.CongDung_Hoang) item;
                    if (cd.getMaCongDung().trim().equalsIgnoreCase(maCD_CT.trim())) {
                        cboCongDung.setSelectedIndex(i);
                        break;
                    }
                }
            }
        }
    }

// 3. Đổ dữ liệu vào bảng (Hiển thị TÊN thay vì MÃ)
    public void fillToTableChiTiet() {
        javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) tblChiTietSanPham.getModel();
        model.setRowCount(0);

        try {
            // 1. Lấy dữ liệu bảng Chi Tiết
            java.util.List<entity.SanPhamChiTiet_Hoang> list = chiTietDAO.findAll();
            
            // 2. Load trước các danh sách thuộc tính để tra cứu tên
            java.util.List<entity.KichCo_Hoang> listKC = kichCoDAO.selectAll();
            java.util.List<entity.MauSac_Hoang> listMau = mauSacDAO.selectAll();
            java.util.List<entity.KieuDang_Hoang> listKD = kieuDangDAO.selectAll();
            java.util.List<entity.KieuKhoa_Hoang> listKK = kieuKhoaDAO.selectAll();
            java.util.List<entity.CongDung_Hoang> listCD = congDungDAO.selectAll();

            for (entity.SanPhamChiTiet_Hoang spct : list) {
                
                // --- XỬ LÝ TÌM TÊN KÍCH CỠ ---
                String tenKichCo = spct.getMaKichCo(); // Mặc định là mã
                for (entity.KichCo_Hoang item : listKC) {
                    if (item.getMaKichCo().equals(spct.getMaKichCo())) {
                        tenKichCo = item.getTenKichCo();
                        break;
                    }
                }

                // --- XỬ LÝ TÌM TÊN MÀU SẮC ---
                String tenMau = spct.getMaMau();
                for (entity.MauSac_Hoang item : listMau) {
                    // Lưu ý: Dùng getMaMau() khớp với Entity bạn đã sửa
                    if (item.getMaMau().equals(spct.getMaMau())) {
                        tenMau = item.getTenMau();
                        break;
                    }
                }

                // --- XỬ LÝ TÌM TÊN KIỂU DÁNG ---
                String tenKieuDang = spct.getMaKieuDang();
                for (entity.KieuDang_Hoang item : listKD) {
                    if (item.getMaKieuDang().equals(spct.getMaKieuDang())) {
                        tenKieuDang = item.getTenKieuDang();
                        break;
                    }
                }

                // --- XỬ LÝ TÌM TÊN KIỂU KHÓA ---
                String tenKieuKhoa = spct.getMaKieuKhoa();
                for (entity.KieuKhoa_Hoang item : listKK) {
                    if (item.getMaKieuKhoa().equals(spct.getMaKieuKhoa())) {
                        tenKieuKhoa = item.getTenKieuKhoa();
                        break;
                    }
                }

                // --- XỬ LÝ TÌM TÊN CÔNG DỤNG ---
                String tenCongDung = spct.getMaCongDung();
                for (entity.CongDung_Hoang item : listCD) {
                    if (item.getMaCongDung().equals(spct.getMaCongDung())) {
                        tenCongDung = item.getTenCongDung();
                        break;
                    }
                }

                // Thêm vào bảng (Dùng biến Tên vừa tìm được)
                model.addRow(new Object[]{
                    spct.getMaSanPhamChiTiet(),
                    spct.getMaSanPham(),
                    spct.getSoLuongTon(),
                    tenKichCo,      // Hiển thị Tên
                    tenMau,         // Hiển thị Tên
                    tenKieuDang,    // Hiển thị Tên
                    tenKieuKhoa,    // Hiển thị Tên
                    tenCongDung,    // Hiển thị Tên
                    spct.getMaVach()
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    // 4. Các nút chức năng (CRUD)
    public void createChiTiet() {
        entity.SanPhamChiTiet_Hoang spct = getFormChiTiet();
        if (spct == null) return;
        
        try {
            // Kiểm tra trùng mã (Tùy chọn)
            // if (chiTietDAO.findById(spct.getMaSanPhamChiTiet()) != null) {...}
            
            chiTietDAO.create(spct);
            fillToTableChiTiet();
            JOptionPane.showMessageDialog(this, "Thêm biến thể thành công!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void updateChiTiet() {
        entity.SanPhamChiTiet_Hoang spct = getFormChiTiet();
        if (spct == null) return;
        
        try {
            chiTietDAO.update(spct);
            fillToTableChiTiet();
            JOptionPane.showMessageDialog(this, "Cập nhật biến thể thành công!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deleteChiTiet() {
        int row = tblChiTietSanPham.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn dòng cần xóa!");
            return;
        }

        String maCT = tblChiTietSanPham.getValueAt(row, 0).toString(); // Cột 0 là Mã Chi Tiết

        if (JOptionPane.showConfirmDialog(this, "Xóa biến thể " + maCT + "?", "Xác nhận", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            try {
                // Gọi đúng hàm delete(id) trong DAO của bạn
                chiTietDAO.delete(maCT);
                fillToTableChiTiet();
                JOptionPane.showMessageDialog(this, "Xóa thành công!");
            } catch (Exception e) {
            }
        }
    }

    // Sự kiện MouseClicked bảng chi tiết
    public void editChiTiet() {
        int row = tblChiTietSanPham.getSelectedRow();
        if (row < 0) return;
        
        String maCT = tblChiTietSanPham.getValueAt(row, 0).toString();
        try {
            entity.SanPhamChiTiet_Hoang spct = chiTietDAO.findById(maCT);
            if (spct != null) {
                setFormChiTiet(spct);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    // Hàm này dùng để lọc bảng chi tiết khi click vào bảng sản phẩm
    public void fillToTableChiTietByMaSP(String maSP) {
        javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) tblChiTietSanPham.getModel();
        model.setRowCount(0);

        try {
            // 1. Lấy dữ liệu theo Mã Sản Phẩm (Thay vì lấy tất cả)
            java.util.List<entity.SanPhamChiTiet_Hoang> list = chiTietDAO.findByMaSanPham(maSP);
            
            // 2. Load trước các danh sách thuộc tính để tra cứu tên
            java.util.List<entity.KichCo_Hoang> listKC = kichCoDAO.selectAll();
            java.util.List<entity.MauSac_Hoang> listMau = mauSacDAO.selectAll();
            java.util.List<entity.KieuDang_Hoang> listKD = kieuDangDAO.selectAll();
            java.util.List<entity.KieuKhoa_Hoang> listKK = kieuKhoaDAO.selectAll();
            java.util.List<entity.CongDung_Hoang> listCD = congDungDAO.selectAll();

            for (entity.SanPhamChiTiet_Hoang spct : list) {
                // --- Lookup Tên (Copy y nguyên logic cũ) ---
                String tenKichCo = spct.getMaKichCo();
                for (entity.KichCo_Hoang item : listKC) {
                    if (item.getMaKichCo().equals(spct.getMaKichCo())) {
                        tenKichCo = item.getTenKichCo(); break;
                    }
                }
                String tenMau = spct.getMaMau();
                for (entity.MauSac_Hoang item : listMau) {
                    if (item.getMaMau().equals(spct.getMaMau())) {
                        tenMau = item.getTenMau(); break;
                    }
                }
                String tenKieuDang = spct.getMaKieuDang();
                for (entity.KieuDang_Hoang item : listKD) {
                    if (item.getMaKieuDang().equals(spct.getMaKieuDang())) {
                        tenKieuDang = item.getTenKieuDang(); break;
                    }
                }
                String tenKieuKhoa = spct.getMaKieuKhoa();
                for (entity.KieuKhoa_Hoang item : listKK) {
                    if (item.getMaKieuKhoa().equals(spct.getMaKieuKhoa())) {
                        tenKieuKhoa = item.getTenKieuKhoa(); break;
                    }
                }
                String tenCongDung = spct.getMaCongDung();
                for (entity.CongDung_Hoang item : listCD) {
                    if (item.getMaCongDung().equals(spct.getMaCongDung())) {
                        tenCongDung = item.getTenCongDung(); break;
                    }
                }

                // Thêm vào bảng
                model.addRow(new Object[]{
                    spct.getMaSanPhamChiTiet(),
                    spct.getMaSanPham(),
                    spct.getSoLuongTon(),
                    tenKichCo,
                    tenMau,
                    tenKieuDang,
                    tenKieuKhoa,
                    tenCongDung,
                    spct.getMaVach()
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void searchAndFilter() {
        String tuKhoa = txtTimKiem.getText().trim();
        String maTH = null;
        Object selected = cboLocThuongHieu.getSelectedItem();
        if (selected instanceof entity.ThuongHieu_Hoang) {
            maTH = ((entity.ThuongHieu_Hoang) selected).getMaThuongHieu();
        } 
        List<entity.SanPham_Hoang> list = repoSP.findByCriteria(tuKhoa, maTH);
        DefaultTableModel model = (DefaultTableModel) tblSanPham.getModel();
        model.setRowCount(0);
        List<entity.ThuongHieu_Hoang> listTH = thDAO.selectAll();
        List<entity.ChatLieu_Hoang> listCL = clDAO.selectAll();

        for (entity.SanPham_Hoang sp : list) {
            String tenTH = sp.getMaThuongHieu();
            for (entity.ThuongHieu_Hoang th : listTH) {
                if (th.getMaThuongHieu().equals(sp.getMaThuongHieu())) {
                    tenTH = th.getTenThuongHieu(); break;
                }
            }
            String tenCL = sp.getMaChatLieu();
            for (entity.ChatLieu_Hoang cl : listCL) {
                if (cl.getMaChatLieu().equals(sp.getMaChatLieu())) {
                    tenCL = cl.getTenChatLieu(); break;
                }
            }
            String giaHienThi = formatTien(sp.getGiaBanLe());

            model.addRow(new Object[]{
                sp.getMaSanPham(),
                sp.getTenSanPham(),
                tenTH,
                tenCL,
                giaHienThi
            });
        }
    }
    
}
