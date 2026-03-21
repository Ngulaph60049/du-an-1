package util; // Đặt nó trong gói util của bạn

import java.awt.Component;
import javax.swing.JOptionPane;

public class MsgBox {

    /**
     * Hiển thị thông báo cảnh báo (Error/Warning)
     * @param parent Là cửa sổ cha (thường là 'this' của JFrame/JDialog)
     * @param message Nội dung thông báo lỗi
     */
    public static void alert(Component parent, String message) {
        JOptionPane.showMessageDialog(parent, message, 
                "Hệ thống quản lý", JOptionPane.WARNING_MESSAGE);
    }
    public static void info(Component parent, String message) {
        JOptionPane.showMessageDialog(parent, message, 
                "Hệ thống quản lý", JOptionPane.INFORMATION_MESSAGE);
    }
    // Bạn có thể thêm các hàm khác như confirm, prompt, v.v.
}