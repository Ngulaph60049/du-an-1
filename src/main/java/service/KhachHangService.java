package service;

import dao.impl.KhachHangDAO;
import entity.KhachHang;
import javax.swing.JOptionPane;
import java.awt.Component;
import java.awt.Window;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import view.AddKhachHang; // 🔥 Cần import View AddKhachHang

public class KhachHangService {
    
    private KhachHangDAO khachHangDAO;

    public KhachHangService() {
        this.khachHangDAO = new KhachHangDAO(); 
    }

    // FIX LỖI C: Đảm bảo phương thức findByMaKH tồn tại và gọi DAO
    public KhachHang findByMaKH(String maKH) {
        try {
            return khachHangDAO.findByMa(maKH); // Gọi DAO đã được sửa
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public KhachHang findBySdt(String sdt) {
        if (sdt == null || sdt.trim().isEmpty()) return null;
        try {
            return khachHangDAO.findBySdt(sdt); // Gọi DAO đã được sửa
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    // Hỗ trợ jTextField1KeyReleased: Xử lý tìm kiếm và hỏi thêm mới KH.
    public KhachHang handleKhachHangSearch(String soDienThoai, Component parentComponent) {
        KhachHang kh = findBySdt(soDienThoai);
        
        if (kh == null) {
            int confirm = JOptionPane.showConfirmDialog(parentComponent, 
                    "Không tìm thấy Khách hàng có SĐT: " + soDienThoai + ". Bạn có muốn thêm mới?", 
                    "Khách hàng không tồn tại", JOptionPane.YES_NO_OPTION);
            
            if (confirm == JOptionPane.YES_OPTION) {
                // 🔥 SỬA: Thay thế thông báo bằng logic mở cửa sổ AddKhachHang
                
                Window parentWindow = SwingUtilities.getWindowAncestor(parentComponent);
                
                // Tạo JDialog modal để chặn màn hình chính
                // Giả sử parentWindow là JFrame. Nếu là JDialog, bạn có thể truyền thẳng.
                JDialog dialog = new JDialog((JFrame) parentWindow, "Thêm Khách Hàng Mới", true);
                
                // Callback sẽ được gọi khi thêm KH thành công trong AddKhachHang.java
                // Mục đích chính của callback là đóng dialog.
                Runnable onKhachHangAddedCallback = () -> {
                    // Logic có thể được thêm vào đây, nhưng việc chính là để dialog đóng
                };

                // Khởi tạo Panel thêm mới (Sử dụng constructor đã sửa chữa)
                AddKhachHang addKhachHangPanel = new AddKhachHang(this, onKhachHangAddedCallback);
                
                // Đặt SĐT tìm kiếm vào trường nhập liệu của AddKhachHang (Giúp người dùng không cần nhập lại)
                addKhachHangPanel.setSoDienThoai(soDienThoai); 

                dialog.setContentPane(addKhachHangPanel);
                dialog.pack();
                dialog.setLocationRelativeTo(parentComponent);
                dialog.setVisible(true); // Chặn ở đây cho đến khi cửa sổ đóng
                
                // Sau khi cửa sổ AddKhachHang đóng, tìm lại KH vừa thêm bằng SĐT 
                // Nếu thêm thành công, KH sẽ được trả về. Nếu người dùng hủy, nó vẫn là null.
                return findBySdt(soDienThoai);
                
            } else {
                // Người dùng chọn KHÔNG thêm mới
                return null;
            }
        }
        return kh; 
    }
    
    public KhachHang addKhachHang(KhachHang khachHang) throws Exception {
        // Kiểm tra ràng buộc (Tùy chọn: SĐT đã tồn tại?)
        if (khachHangDAO.findBySdt(khachHang.getSoDienThoai()) != null) {
            throw new Exception("Số điện thoại này đã được đăng ký cho khách hàng khác.");
        }
        
        // Gọi DAO insert
        int result = khachHangDAO.insert(khachHang);
        if (result > 0) {
            // Sau khi insert, đối tượng khachHang đã có MaKhachHang được sinh ra
            return khachHang; 
        } else {
            throw new Exception("Thêm khách hàng vào cơ sở dữ liệu thất bại.");
        }
    }
}