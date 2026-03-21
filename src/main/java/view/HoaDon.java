/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package view;

import dao.impl.HoaDonDao_ngu;
import entity.HoaDonChiTietViewModel_ngu;
import entity.HoaDonViewModel_ngu;
import java.util.List;
import javax.swing.table.DefaultTableModel;
import java.text.NumberFormat;
import java.util.Locale;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.poi.ss.util.CellRangeAddress;
import java.io.FileOutputStream;
import java.io.File;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;
import java.awt.print.PrinterException;
import java.util.logging.Level;
import java.util.logging.Logger;


/**
 *
 * @author Lenovo
 */
public class HoaDon extends javax.swing.JPanel {

    private HoaDonDao_ngu hoaDonDao = new HoaDonDao_ngu();
private DefaultTableModel tableModel;

    public HoaDon() {
        initComponents();
        initEvents();
        loadTableHoaDon();
        initAutoCalculate();
    }
    
    
    
    public void loadTableHoaDon() {
    // 1. Lấy dữ liệu từ database
        List<HoaDonViewModel_ngu> listHD = hoaDonDao.getAllHoaDon();
    
    // 2. Lấy model của bảng
    tableModel = (DefaultTableModel) tbl_HoaDon.getModel();
    
    // 3. Xóa dữ liệu cũ (nếu có)
    tableModel.setRowCount(0);
    
    // 4. Định nghĩa tên cột cho đúng với hình ảnh (nếu chưa set trong Design)
    // Nếu bạn đã set cột trong Design của NetBeans rồi thì có thể bỏ dòng này
    String[] columnNames = {"Mã HD", "Tên Nhân Viên", "Tên Khách Hàng", "Trạng Thái", "Ngày Tạo"};
    tableModel.setColumnIdentifiers(columnNames);

    // 5. Đổ dữ liệu vào bảng
    for (HoaDonViewModel_ngu hd : listHD) {
        tableModel.addRow(new Object[]{
            hd.getMaHD(),
            hd.getTenNhanVien(),
            hd.getTenKhachHang(), // Sẽ tự xử lý nếu null nhờ getter ở Model
            hd.getTrangThai(),
            hd.getNgayTao()
        });
    }
}
    
    // Hàm hiển thị dữ liệu lên bảng chi tiết (bảng dưới)
private void loadTableChiTiet(String maHD) {
    List<HoaDonChiTietViewModel_ngu> listCT = hoaDonDao.getChiTietByMaHD(maHD);
    DefaultTableModel modelCT = (DefaultTableModel) tblChiTietHoaDon.getModel();
    modelCT.setRowCount(0);

    // 1. Tạo formatter cho tiền tệ Việt Nam
    NumberFormat currencyFormatter = NumberFormat.getCurrencyInstance(new Locale("vi", "VN"));

    int stt = 1;
    for (HoaDonChiTietViewModel_ngu item : listCT) {
        modelCT.addRow(new Object[]{
            stt++,
            item.getMaSP(),
            item.getTenSP(),
            item.getSoLuong(),
            // 2. Áp dụng format vào các cột tiền
            currencyFormatter.format(item.getDonGia()),     
            currencyFormatter.format(item.getGiamGia()),    
            currencyFormatter.format(item.getThanhTien()),  
            item.getTrangThai()
        });
    }
}

// Trong hàm khởi tạo (Constructor) hoặc sự kiện windowOpened, hãy thêm code lắng nghe sự kiện click:
public void initEvents() {
    tbl_HoaDon.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseClicked(java.awt.event.MouseEvent evt) {
            // 1. Lấy dòng được chọn
            int selectedRow = tbl_HoaDon.getSelectedRow();
            
            if (selectedRow >= 0) {
                // 2. Lấy Mã Hóa Đơn từ cột đầu tiên (index 0) của dòng đó
                String maHD = tbl_HoaDon.getValueAt(selectedRow, 0).toString();
                
                // 3. Gọi hàm load dữ liệu xuống bảng chi tiết
                loadTableChiTiet(maHD);
            }
        }
    });
   
}

// 1. Hàm tính toán tiền thừa
private void tinhTienThua() {
    try {
        // Lấy tổng tiền hàng (giả sử bạn đã lưu hoặc lấy từ text field tongTien)
        // Lưu ý: Cần hàm chuyển đổi chuỗi tiền (ví dụ "100,000") về số để tính
        long tongTien = parseMoney(txtTongTien.getText()); 
        
        long giamGia = 0;
        if (!txtGiamGia.getText().isEmpty()) {
            giamGia = parseMoney(txtGiamGia.getText());
        }

        long khachDua = 0;
        if (!txtTienKhachDua.getText().isEmpty()) {
            khachDua = parseMoney(txtTienKhachDua.getText());
        }

        // Tính toán: Phải thu = Tổng - Giảm
        long phaiThu = tongTien - giamGia;
        long tienThua = khachDua - phaiThu;

        // Hiển thị kết quả (Format lại thành tiền tệ)
        // Nếu tiền thừa < 0 thì vẫn hiện số âm để biết khách đưa thiếu
        txtTienThua.setText(formatMoney(tienThua)); 

    } catch (Exception e) {
        // Nếu nhập lỗi (chữ cái) thì bỏ qua hoặc set 0
    }
}

// Hàm phụ trợ: Chuyển String có dấu phẩy về số long
private long parseMoney(String price) {
    try {
        return Long.parseLong(price.replace(",", "").replace(".", "").replace(" VNĐ", "").trim());
    } catch (Exception e) {
        return 0;
    }
}
// Hàm phụ trợ: Format số long thành String tiền tệ
private String formatMoney(long money) {
    java.text.DecimalFormat df = new java.text.DecimalFormat("#,###");
    return df.format(money);
}

// 2. Gán sự kiện vào ô "Tiền khách đưa" và "Giảm giá"
// Gọi hàm này trong initEvents()
private void initAutoCalculate() {
    // Khi gõ vào ô Tiền khách đưa -> Tự tính
    txtTienKhachDua.getDocument().addDocumentListener(new DocumentListener() {
        public void insertUpdate(DocumentEvent e) { tinhTienThua(); }
        public void removeUpdate(DocumentEvent e) { tinhTienThua(); }
        public void changedUpdate(DocumentEvent e) { tinhTienThua(); }
    });
    
    // Khi gõ vào ô Giảm giá -> Tự tính
    txtGiamGia.getDocument().addDocumentListener(new DocumentListener() {
        public void insertUpdate(DocumentEvent e) { tinhTienThua(); }
        public void removeUpdate(DocumentEvent e) { tinhTienThua(); }
        public void changedUpdate(DocumentEvent e) { tinhTienThua(); }
    });
}

private void xuatExcel() {
    // 1. Kiểm tra xem đã chọn hóa đơn chưa
    if (txtMaNhanVien.getText().isEmpty()) {
        JOptionPane.showMessageDialog(this, "Chưa có thông tin hóa đơn để xuất!");
        return;
    }

    try {
        // 2. Chọn nơi lưu file
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Chọn nơi lưu Hóa Đơn");
        int userSelection = fileChooser.showSaveDialog(this);

        if (userSelection == JFileChooser.APPROVE_OPTION) {
            File fileToSave = fileChooser.getSelectedFile();
            String filePath = fileToSave.getAbsolutePath();
            if (!filePath.endsWith(".xlsx")) {
                filePath += ".xlsx";
            }

            // 3. Tạo Workbook (File Excel)
            Workbook workbook = new XSSFWorkbook();
            Sheet sheet = workbook.createSheet("Hóa Đơn");

            // --- PHẦN 1: THÔNG TIN CHUNG (HEADER) ---
            
            // Tạo Style cho Tiêu đề lớn
            CellStyle titleStyle = workbook.createCellStyle();
            Font titleFont = workbook.createFont();
            titleFont.setBold(true);
            titleFont.setFontHeightInPoints((short) 16);
            titleStyle.setFont(titleFont);
            titleStyle.setAlignment(HorizontalAlignment.CENTER);

            // Dòng 0: Tiêu đề "HÓA ĐƠN BÁN HÀNG"
            Row titleRow = sheet.createRow(0);
            Cell titleCell = titleRow.createCell(0);
            titleCell.setCellValue("HÓA ĐƠN BÁN HÀNG");
            titleCell.setCellStyle(titleStyle);
            // Gộp ô cho đẹp (từ cột 0 đến cột 6)
            sheet.addMergedRegion(new CellRangeAddress(0, 0, 0, 6));

            // Dòng 2: Thông tin hóa đơn
            int rowIdx = 2;
            sheet.createRow(rowIdx++).createCell(0).setCellValue("Mã Hóa Đơn: " + txtMaNhanVien.getText());
            sheet.createRow(rowIdx++).createCell(0).setCellValue("Ngày Tạo: " + txtNgayTao.getText());
            sheet.createRow(rowIdx++).createCell(0).setCellValue("Nhân Viên: " + txtTenNhanVien.getText());
            sheet.createRow(rowIdx++).createCell(0).setCellValue("Khách Hàng: " + txtTenKhachHang.getText());
            sheet.createRow(rowIdx++).createCell(0).setCellValue("SĐT: " + txtSDT.getText());
            
            // Cách ra 1 dòng trống
            rowIdx++;

            // --- PHẦN 2: DANH SÁCH SẢN PHẨM (TABLE) ---
            
            // Tạo Style cho Header bảng
            CellStyle headerStyle = workbook.createCellStyle();
            Font headerFont = workbook.createFont();
            headerFont.setBold(true);
            headerStyle.setFont(headerFont);
            headerStyle.setBorderBottom(BorderStyle.THIN);
            headerStyle.setBorderTop(BorderStyle.THIN);
            headerStyle.setBorderLeft(BorderStyle.THIN);
            headerStyle.setBorderRight(BorderStyle.THIN);

            // Tạo dòng Header của bảng
            Row tableHeaderRow = sheet.createRow(rowIdx++);
            for (int i = 0; i < tblChiTietHoaDon.getColumnCount(); i++) {
                Cell cell = tableHeaderRow.createCell(i);
                cell.setCellValue(tblChiTietHoaDon.getColumnName(i));
                cell.setCellStyle(headerStyle);
            }

            // Đổ dữ liệu từ JTable vào Excel
            for (int i = 0; i < tblChiTietHoaDon.getRowCount(); i++) {
                Row row = sheet.createRow(rowIdx++);
                for (int j = 0; j < tblChiTietHoaDon.getColumnCount(); j++) {
                    Object value = tblChiTietHoaDon.getValueAt(i, j);
                    Cell cell = row.createCell(j);
                    if (value != null) {
                        cell.setCellValue(value.toString());
                    }
                }
            }

            // Cách ra 1 dòng
            rowIdx++;

            // --- PHẦN 3: TỔNG KẾT TIỀN (FOOTER) ---
            
            // Style in đậm cho phần tổng tiền
            CellStyle boldStyle = workbook.createCellStyle();
            boldStyle.setFont(headerFont); 

            Row rowTong = sheet.createRow(rowIdx++);
            rowTong.createCell(4).setCellValue("Tổng tiền hàng:");
            rowTong.createCell(5).setCellValue(txtTongTien.getText());

            Row rowGiam = sheet.createRow(rowIdx++);
            rowGiam.createCell(4).setCellValue("Giảm giá:");
            rowGiam.createCell(5).setCellValue(txtGiamGia.getText());

            Row rowKhachDua = sheet.createRow(rowIdx++);
            rowKhachDua.createCell(4).setCellValue("Khách đưa:");
            rowKhachDua.createCell(5).setCellValue(txtTienKhachDua.getText());

            Row rowTienThua = sheet.createRow(rowIdx++);
            Cell labelTienThua = rowTienThua.createCell(4);
            labelTienThua.setCellValue("Tiền thừa:");
            labelTienThua.setCellStyle(boldStyle); // In đậm chữ Tiền thừa
            
            Cell valTienThua = rowTienThua.createCell(5);
            valTienThua.setCellValue(txtTienThua.getText());
            valTienThua.setCellStyle(boldStyle); // In đậm số tiền

            // Tự động chỉnh độ rộng cột cho đẹp
            for (int i = 0; i < 7; i++) {
                sheet.autoSizeColumn(i);
            }

            // 4. Lưu file ra ổ đĩa
            try (FileOutputStream fileOut = new FileOutputStream(filePath)) {
                workbook.write(fileOut);
                JOptionPane.showMessageDialog(this, "Xuất hóa đơn thành công!\nĐường dẫn: " + filePath);
            }
            workbook.close();
        }
    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Lỗi xuất file: " + e.getMessage());
    }
}

private void fillDataLenForm(String maHD) {
    HoaDonViewModel_ngu hd = hoaDonDao.getHDBangMa(maHD);
    if (hd == null) return;

    // Format định dạng tiền và ngày
    DecimalFormat df = new DecimalFormat("###,###");
    SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");

    // Đổ dữ liệu text
    txtMaNhanVien.setText(hd.getMaNV());
    txtTenNhanVien.setText(hd.getTenNhanVien());
    txtTenKhachHang.setText(hd.getTenKhachHang()== null ? "Khách lẻ" : hd.getTenKhachHang());
    txtSDT.setText(hd.getSdt() == null ? "" : hd.getSdt());
    txtDiaChi.setText(hd.getDiaChi() == null ? "" : hd.getDiaChi());
    txtNgayTao.setText(sdf.format(hd.getNgayTao()));
    txtTrangThai.setText(hd.getTrangThai());

    // Đổ dữ liệu tiền (Kiểm tra null để tránh lỗi)
    txtTongTien.setText(df.format(hd.getTongTien()));
    
    if (hd.getGiamGia() != null) txtGiamGia.setText(df.format(hd.getGiamGia()));
    else txtGiamGia.setText("0");
    
    if (hd.getTienKhachDua() != null) txtTienKhachDua.setText(df.format(hd.getTienKhachDua()));
    else txtTienKhachDua.setText("0");
    
    if (hd.getTienThua() != null) txtTienThua.setText(df.format(hd.getTienThua()));
    else txtTienThua.setText("0");
}

private void inHoaDon() {
    // 1. Kiểm tra xem đã chọn hóa đơn chưa
    if (txtMaNhanVien.getText().isEmpty() || tblChiTietHoaDon.getRowCount() == 0) {
        JOptionPane.showMessageDialog(this, "Chưa có thông tin hóa đơn để in!");
        return;
    }

    // 2. Tạo nội dung hóa đơn (Bill)
    // Dùng StringBuilder để nối chuỗi cho nhanh
    StringBuilder bill = new StringBuilder();
    
    // --- Header ---
    bill.append("=============================================\n");
    bill.append("              CỬA HÀNG FCAP                  \n");
    bill.append("               ĐC: Hà Nội                    \n");
    bill.append("=============================================\n");
    bill.append("            HÓA ĐƠN THANH TOÁN               \n");
    bill.append("=============================================\n");
    
    // --- Thông tin chung ---
    bill.append("Ngày lập:   ").append(txtNgayTao.getText()).append("\n");
    bill.append("Mã hóa đơn: ").append(txtMaNhanVien.getText()).append("\n"); // Lưu ý: Bạn đang dùng txtMaNhanVien để hiện Mã HD
    bill.append("Nhân viên:  ").append(txtTenNhanVien.getText()).append("\n");
    bill.append("Khách hàng: ").append(txtTenKhachHang.getText()).append("\n");
    bill.append("SĐT KH:     ").append(txtSDT.getText()).append("\n");
    bill.append("---------------------------------------------\n");
    
    // --- Tiêu đề bảng sản phẩm ---
    // Căn chỉnh cột: Tên(20) SL(5) Giá(10) ThànhTiền(10)
    bill.append(String.format("%-20s %-5s %-12s %-12s\n", "Tên SP", "SL", "Đơn Giá", "T.Tiền"));
    bill.append("---------------------------------------------\n");
    
    // --- Danh sách sản phẩm (Lấy từ bảng tblChiTietHoaDon) ---
    for (int i = 0; i < tblChiTietHoaDon.getRowCount(); i++) {
        String tenSP = tblChiTietHoaDon.getValueAt(i, 2).toString(); // Cột 2 là Tên SP
        String soLuong = tblChiTietHoaDon.getValueAt(i, 3).toString(); // Cột 3 là Số lượng
        String donGia = tblChiTietHoaDon.getValueAt(i, 4).toString();  // Cột 4 là Đơn giá
        String thanhTien = tblChiTietHoaDon.getValueAt(i, 6).toString(); // Cột 6 là Thành tiền
        
        // Nếu tên dài quá thì cắt bớt cho đẹp
        if (tenSP.length() > 20) {
            tenSP = tenSP.substring(0, 17) + "...";
        }
        
        bill.append(String.format("%-20s %-5s %-12s %-12s\n", tenSP, soLuong, donGia, thanhTien));
    }
    
    bill.append("---------------------------------------------\n");
    
    // --- Tổng kết tiền ---
    bill.append("Tổng tiền:      ").append(txtTongTien.getText()).append("\n");
    bill.append("Giảm giá:       ").append(txtGiamGia.getText()).append("\n");
    bill.append("Khách đưa:      ").append(txtTienKhachDua.getText()).append("\n");
    bill.append("Tiền thừa:      ").append(txtTienThua.getText()).append("\n");
    
    bill.append("=============================================\n");
    bill.append("      CẢM ƠN QUÝ KHÁCH & HẸN GẶP LẠI!        \n");
    bill.append("=============================================\n");

    // 3. Tiến hành In
    // Tạo một vùng văn bản tạm thời để chứa nội dung in
    JTextArea textArea = new JTextArea(bill.toString());
    
    try {
        // Hàm print() có sẵn của Java Swing sẽ mở hộp thoại máy in
        boolean complete = textArea.print(); 
        
        if (complete) {
            JOptionPane.showMessageDialog(this, "In hóa đơn thành công!");
        } else {
            JOptionPane.showMessageDialog(this, "Đã hủy in!");
        }
    } catch (PrinterException ex) {
        Logger.getLogger(HoaDon.class.getName()).log(Level.SEVERE, null, ex);
        JOptionPane.showMessageDialog(this, "Lỗi khi in: " + ex.getMessage());
    }
}

private void lamMoiForm() {
    // 1. Xóa trắng các ô nhập liệu (Text Field)
    // Lưu ý: Đặt về rỗng "" hoặc "0" tùy loại dữ liệu
    txtMaNhanVien.setText(""); 
    txtTenNhanVien.setText("");
    txtTenKhachHang.setText("");
    txtSDT.setText("");
    txtDiaChi.setText("");
    txtNgayTao.setText("");
    txtTrangThai.setText("");
    
    // Các ô tiền tệ
    txtTongTien.setText("");
    txtGiamGia.setText("");     
    txtTienKhachDua.setText("");
    txtTienThua.setText("");
    
    // 2. Reset các bộ lọc (Combobox) về mặc định (Nếu cần)
    cboThoiGian.setSelectedIndex(0); 
    cboTrangThai.setSelectedIndex(0);
    cboPhuongThucThanhToan.setSelectedIndex(0);
    
    // 3. Xóa dữ liệu bảng chi tiết (Bảng dưới)
    DefaultTableModel modelCT = (DefaultTableModel) tblChiTietHoaDon.getModel();
    modelCT.setRowCount(0);
    
    // 4. Bỏ chọn dòng trên bảng danh sách (Bảng trên)
    tbl_HoaDon.clearSelection();
    
    // 5. Load lại dữ liệu mới nhất từ Database cho bảng danh sách
    loadTableHoaDon();
}

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel5 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbl_HoaDon = new javax.swing.JTable();
        jPanel6 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblChiTietHoaDon = new javax.swing.JTable();
        txtTimKiem = new javax.swing.JTextField();
        btnTimKiem = new javax.swing.JButton();
        jLabel10 = new javax.swing.JLabel();
        cboThoiGian = new javax.swing.JComboBox<>();
        jLabel11 = new javax.swing.JLabel();
        cboTrangThai = new javax.swing.JComboBox<>();
        jLabel12 = new javax.swing.JLabel();
        cboPhuongThucThanhToan = new javax.swing.JComboBox<>();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        txtGiamGia = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        txtTienKhachDua = new javax.swing.JTextField();
        jLabel15 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        txtTienThua = new javax.swing.JTextField();
        txtMaNhanVien = new javax.swing.JTextField();
        btnInHoaDon = new javax.swing.JButton();
        txtTenNhanVien = new javax.swing.JTextField();
        btnXuatExcel = new javax.swing.JButton();
        txtTenKhachHang = new javax.swing.JTextField();
        btnLamMoi = new javax.swing.JButton();
        txtSDT = new javax.swing.JTextField();
        btnXoa = new javax.swing.JButton();
        txtDiaChi = new javax.swing.JTextField();
        txtTongTien = new javax.swing.JTextField();
        txtNgayTao = new javax.swing.JTextField();
        txtTrangThai = new javax.swing.JTextField();

        setBackground(new java.awt.Color(255, 255, 255));

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jPanel5.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(153, 153, 153)), "Danh sách hóa đơn", javax.swing.border.TitledBorder.LEFT, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 12), new java.awt.Color(0, 153, 153))); // NOI18N

        tbl_HoaDon.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Mã HD", "Tên Nhân Viên", "Tên Khách Hàng", "Trạng Thái", "Ngày Tạo"
            }
        ));
        tbl_HoaDon.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbl_HoaDonMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tbl_HoaDon);

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addComponent(jScrollPane1)
                .addContainerGap())
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 239, Short.MAX_VALUE)
                .addContainerGap())
        );

        jPanel6.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(153, 153, 153)), "Hóa đơn chi tiết", javax.swing.border.TitledBorder.LEFT, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 12), new java.awt.Color(0, 153, 153))); // NOI18N

        tblChiTietHoaDon.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null}
            },
            new String [] {
                "STT", "Mã SP", "Tên SP", "Số Lượng", "Đơn giá", "Giảm giá", "Thành Tiền", "Trạng thái"
            }
        ));
        jScrollPane2.setViewportView(tblChiTietHoaDon);

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel6Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 758, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(150, 150, 150))
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 242, Short.MAX_VALUE)
        );

        btnTimKiem.setText("Tìm kiếm");
        btnTimKiem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTimKiemActionPerformed(evt);
            }
        });

        jLabel10.setText("Thời gian:");

        cboThoiGian.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Tất cả", "Hôm nay", "Tháng này", "Năm nay" }));
        cboThoiGian.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboThoiGianActionPerformed(evt);
            }
        });

        jLabel11.setText("Trạng thái:");

        cboTrangThai.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Tất cả", "Đã thanh toán", "Chưa thanh toán" }));
        cboTrangThai.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboTrangThaiActionPerformed(evt);
            }
        });

        jLabel12.setText("Phương thức thanh toán:");

        cboPhuongThucThanhToan.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Tất cả", "Tiền mặt", "Chuyển khoản" }));
        cboPhuongThucThanhToan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboPhuongThucThanhToanActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, 778, Short.MAX_VALUE)
                        .addGroup(jPanel1Layout.createSequentialGroup()
                            .addGap(10, 10, 10)
                            .addComponent(jLabel10)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(cboThoiGian, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(58, 58, 58)
                            .addComponent(jLabel11)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(cboTrangThai, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(61, 61, 61)
                            .addComponent(jLabel12)))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(cboPhuongThucThanhToan, javax.swing.GroupLayout.PREFERRED_SIZE, 134, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(txtTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, 189, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(49, 49, 49)
                                .addComponent(btnTimKiem)))
                        .addGap(13, 13, 13))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnTimKiem))
                .addGap(21, 21, 21)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel10)
                    .addComponent(cboThoiGian, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel11)
                    .addComponent(cboTrangThai, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel12)
                    .addComponent(cboPhuongThucThanhToan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 40, Short.MAX_VALUE)
                .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(33, 33, 33))
        );

        jLabel1.setText("Mã nhân viên:");

        jLabel2.setText("Tên nhân viên:");

        jLabel3.setText("Tên khách hàng:");

        jLabel13.setText("Giảm giá");

        jLabel4.setText("SĐT:");

        jLabel5.setText("Địa chỉ:");

        jLabel14.setText("Tiền khách đưa");

        jLabel6.setText("Tổng tiền hàng:");

        jLabel7.setText("Ngày tạo:");

        jLabel15.setText("Tiền thừa");

        jLabel8.setText("Trạng thái:");

        txtTienThua.setEditable(false);

        btnInHoaDon.setBackground(new java.awt.Color(255, 153, 0));
        btnInHoaDon.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnInHoaDon.setForeground(new java.awt.Color(255, 255, 255));
        btnInHoaDon.setText("In Hóa Đơn");
        btnInHoaDon.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnInHoaDonActionPerformed(evt);
            }
        });

        btnXuatExcel.setBackground(new java.awt.Color(255, 153, 0));
        btnXuatExcel.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnXuatExcel.setForeground(new java.awt.Color(255, 255, 255));
        btnXuatExcel.setText("Xuất Excel");
        btnXuatExcel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnXuatExcelActionPerformed(evt);
            }
        });

        btnLamMoi.setBackground(new java.awt.Color(255, 153, 0));
        btnLamMoi.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnLamMoi.setForeground(new java.awt.Color(255, 255, 255));
        btnLamMoi.setText("Làm Mới");
        btnLamMoi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLamMoiActionPerformed(evt);
            }
        });

        btnXoa.setBackground(new java.awt.Color(255, 153, 0));
        btnXoa.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnXoa.setForeground(new java.awt.Color(255, 255, 255));
        btnXoa.setText("Xóa Hóa Đơn");
        btnXoa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnXoaActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(886, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtGiamGia, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 189, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addGroup(layout.createSequentialGroup()
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jLabel5)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jLabel2)
                                    .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addComponent(jLabel1))
                            .addGap(18, 18, 18)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(txtTenNhanVien, javax.swing.GroupLayout.PREFERRED_SIZE, 189, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(txtMaNhanVien, javax.swing.GroupLayout.PREFERRED_SIZE, 189, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(txtTenKhachHang, javax.swing.GroupLayout.PREFERRED_SIZE, 189, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(txtSDT, javax.swing.GroupLayout.PREFERRED_SIZE, 189, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(txtDiaChi, javax.swing.GroupLayout.PREFERRED_SIZE, 189, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGroup(layout.createSequentialGroup()
                            .addComponent(jLabel14)
                            .addGap(23, 23, 23)
                            .addComponent(txtTienKhachDua, javax.swing.GroupLayout.PREFERRED_SIZE, 189, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(layout.createSequentialGroup()
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jLabel7)
                                .addComponent(jLabel8)
                                .addComponent(jLabel13)
                                .addComponent(jLabel15)
                                .addComponent(jLabel6))
                            .addGap(21, 21, 21)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(txtTongTien)
                                .addComponent(txtNgayTao)
                                .addComponent(txtTrangThai)
                                .addComponent(txtTienThua, javax.swing.GroupLayout.PREFERRED_SIZE, 189, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                            .addComponent(btnInHoaDon, javax.swing.GroupLayout.PREFERRED_SIZE, 123, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(btnXoa, javax.swing.GroupLayout.PREFERRED_SIZE, 123, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(btnXuatExcel, javax.swing.GroupLayout.PREFERRED_SIZE, 123, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGap(11, 11, 11)))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(btnLamMoi, javax.swing.GroupLayout.PREFERRED_SIZE, 123, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(171, 171, 171)))
                .addGap(67, 67, 67))
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 463, Short.MAX_VALUE)))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtMaNhanVien, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1))
                .addGap(24, 24, 24)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtTenNhanVien, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2))
                .addGap(22, 22, 22)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtTenKhachHang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3))
                .addGap(26, 26, 26)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtSDT, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4))
                .addGap(24, 24, 24)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtDiaChi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(txtNgayTao, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel7))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(42, 42, 42)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel8)
                            .addComponent(txtTrangThai, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(14, 14, 14)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtGiamGia, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel13))))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtTienKhachDua, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel14))
                .addGap(18, 45, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel15)
                    .addComponent(txtTienThua, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(23, 23, 23)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(txtTongTien, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(37, 37, 37)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnInHoaDon, javax.swing.GroupLayout.PREFERRED_SIZE, 62, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnXuatExcel, javax.swing.GroupLayout.PREFERRED_SIZE, 62, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(29, 29, 29)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnLamMoi, javax.swing.GroupLayout.PREFERRED_SIZE, 62, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnXoa, javax.swing.GroupLayout.PREFERRED_SIZE, 62, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(29, 29, 29))
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void tbl_HoaDonMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbl_HoaDonMouseClicked
        // TODO add your handling code here:
// 1. Lấy dòng được chọn
    int selectedRow = tbl_HoaDon.getSelectedRow();

    if (selectedRow >= 0) {
        // 2. Lấy Mã Hóa Đơn từ cột đầu tiên (index 0)
        String maHD = tbl_HoaDon.getValueAt(selectedRow, 0).toString();

        // 3. Load dữ liệu xuống bảng chi tiết
        loadTableChiTiet(maHD);
        
        // 4. Load dữ liệu lên Form bên phải
        fillDataLenForm(maHD);
    }
    }//GEN-LAST:event_tbl_HoaDonMouseClicked

    private void btnInHoaDonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnInHoaDonActionPerformed
        // TODO add your handling code here:
        inHoaDon();
    }//GEN-LAST:event_btnInHoaDonActionPerformed

    private void btnXuatExcelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXuatExcelActionPerformed
        // TODO add your handling code here:
        xuatExcel();
    }//GEN-LAST:event_btnXuatExcelActionPerformed

    private void btnLamMoiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLamMoiActionPerformed
        // TODO add your handling code here:
        lamMoiForm();
    }//GEN-LAST:event_btnLamMoiActionPerformed

    private void btnTimKiemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTimKiemActionPerformed
        // TODO add your handling code here:
        // 1. Lấy giá trị từ giao diện
    String tuKhoa = txtTimKiem.getText().trim();
    String thoiGian = cboThoiGian.getSelectedItem().toString();
    
    // --- SỬA ĐOẠN NÀY ---
    String trangThaiUI = cboTrangThai.getSelectedItem().toString();
    String trangThaiDB = "Tất cả"; // Giá trị sẽ gửi xuống DB

    // Ánh xạ từ Giao diện -> Database
    if (trangThaiUI.equals("Chưa thanh toán")) {
        trangThaiDB = "Hóa đơn chờ"; // Chữ chính xác trong DB của bạn
    } else if (trangThaiUI.equals("Đã thanh toán")) {
        trangThaiDB = "Đã thanh toán"; // Hoặc "Hoàn thành" tùy DB của bạn
    } else {
        trangThaiDB = "Tất cả";
    }
    // ---------------------

    String pttt = cboPhuongThucThanhToan.getSelectedItem().toString();
    
    // 2. Gọi hàm Search với giá trị đã ánh xạ (trangThaiDB)
    // Lưu ý: Phải sửa tham số thứ 3 thành trangThaiDB
    List<HoaDonViewModel_ngu> listKetQua = hoaDonDao.search(tuKhoa, thoiGian, trangThaiDB, pttt);
    
    // ... (Phần code đổ dữ liệu vào bảng giữ nguyên) ...
    tableModel = (DefaultTableModel) tbl_HoaDon.getModel();
    tableModel.setRowCount(0);
    
    for (HoaDonViewModel_ngu hd : listKetQua) {
        tableModel.addRow(new Object[]{
            hd.getMaHD(),
            hd.getTenNhanVien(),
            hd.getTenKhachHang() == null ? "Khách lẻ" : hd.getTenKhachHang(),
            hd.getTrangThai(),
            hd.getNgayTao()
        });
    }
    }//GEN-LAST:event_btnTimKiemActionPerformed

    private void cboThoiGianActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboThoiGianActionPerformed
        // TODO add your handling code here:
        btnTimKiemActionPerformed(null);
    }//GEN-LAST:event_cboThoiGianActionPerformed

    private void cboTrangThaiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboTrangThaiActionPerformed
        // TODO add your handling code here:
        btnTimKiemActionPerformed(null);
    }//GEN-LAST:event_cboTrangThaiActionPerformed

    private void cboPhuongThucThanhToanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboPhuongThucThanhToanActionPerformed
        // TODO add your handling code here:
        btnTimKiemActionPerformed(null);
    }//GEN-LAST:event_cboPhuongThucThanhToanActionPerformed

    private void btnXoaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXoaActionPerformed
        // TODO add your handling code here:
        // 1. Kiểm tra chọn dòng
    int row = tbl_HoaDon.getSelectedRow();
    if (row == -1) {
        JOptionPane.showMessageDialog(this, "Vui lòng chọn hóa đơn muốn xóa/hủy!");
        return;
    }
    
    // 2. Lấy thông tin
    String maHD = tbl_HoaDon.getValueAt(row, 0).toString();
    
    // --- [SỬA ĐỔI] TÔI ĐÃ BỎ QUA ĐOẠN NÀY ĐỂ BẠN XÓA ĐƯỢC TẤT CẢ ---
    // String trangThai = tbl_HoaDon.getValueAt(row, 3).toString();
    // if (trangThai.equalsIgnoreCase("Đã thanh toán")) {
    //     JOptionPane.showMessageDialog(this, "Hóa đơn này đã thu tiền, không thể hủy!");
    //     return;
    // }
    // ---------------------------------------------------------------

    // 3. Hỏi xác nhận
    int confirm = JOptionPane.showConfirmDialog(this, 
            "Bạn có chắc chắn muốn xử lý hóa đơn " + maHD + " không?", 
            "Xác nhận", 
            JOptionPane.YES_NO_OPTION);
            
    if (confirm == JOptionPane.YES_OPTION) {
        // 4. Thực hiện lệnh
        
        // LỰA CHỌN A: Nếu muốn ĐỔI TRẠNG THÁI thành "Đã hủy" (Dữ liệu vẫn còn để xem)
        // boolean ketQua = hoaDonDao.huyHoaDon(maHD);

        // LỰA CHỌN B: Nếu muốn XÓA VĨNH VIỄN khỏi Database (Biến mất hoàn toàn)
        // (Dùng hàm xoaHoaDon tôi đã gửi ở các bước trước)
        boolean ketQua = hoaDonDao.xoaHoaDon(maHD); 
        
        if (ketQua) {
            JOptionPane.showMessageDialog(this, "Thao tác thành công!");
            
            // Load lại bảng
            btnLamMoiActionPerformed(null); 
        } else {
            JOptionPane.showMessageDialog(this, "Gặp lỗi khi xóa/hủy! (Kiểm tra lại xem đã xóa bảng chi tiết chưa)");
        }
    }
    }//GEN-LAST:event_btnXoaActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnInHoaDon;
    private javax.swing.JButton btnLamMoi;
    private javax.swing.JButton btnTimKiem;
    private javax.swing.JButton btnXoa;
    private javax.swing.JButton btnXuatExcel;
    private javax.swing.JComboBox<String> cboPhuongThucThanhToan;
    private javax.swing.JComboBox<String> cboThoiGian;
    private javax.swing.JComboBox<String> cboTrangThai;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable tblChiTietHoaDon;
    private javax.swing.JTable tbl_HoaDon;
    private javax.swing.JTextField txtDiaChi;
    private javax.swing.JTextField txtGiamGia;
    private javax.swing.JTextField txtMaNhanVien;
    private javax.swing.JTextField txtNgayTao;
    private javax.swing.JTextField txtSDT;
    private javax.swing.JTextField txtTenKhachHang;
    private javax.swing.JTextField txtTenNhanVien;
    private javax.swing.JTextField txtTienKhachDua;
    private javax.swing.JTextField txtTienThua;
    private javax.swing.JTextField txtTimKiem;
    private javax.swing.JTextField txtTongTien;
    private javax.swing.JTextField txtTrangThai;
    // End of variables declaration//GEN-END:variables

}
