/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util;

import java.awt.Color;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import javax.swing.JTextField;

public class Placeholder {

   
    public static void setupPlaceholder(final JTextField textField, final String placeholderText) {
        // 1. Thiết lập màu chữ ban đầu (xám) và text là placeholder
        textField.setForeground(Color.GRAY);
        textField.setText(placeholderText);

        textField.addFocusListener(new FocusListener() {
            @Override
            public void focusGained(FocusEvent e) {
                // 2. Khi con trỏ nhấp vào ô (Focus Gained)
                if (textField.getText().equals(placeholderText)) {
                    textField.setText(""); // Xóa placeholder
                    textField.setForeground(Color.BLACK); // Đổi màu chữ về đen (hoặc màu chữ chính)
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                // 3. Khi con trỏ rời khỏi ô (Focus Lost)
                if (textField.getText().isEmpty()) {
                    textField.setForeground(Color.GRAY); // Đổi màu chữ về xám
                    textField.setText(placeholderText); // Hiển thị lại placeholder
                }
            }
        });
    }
}
