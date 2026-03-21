/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util;

import java.util.UUID;

/**
 *
 * @author Lenovo
 */
public class AppUtils {
    public static String generateUniqueCode(int length) {
        // Sử dụng UUID để đảm bảo tính duy nhất cao
        String uuid = UUID.randomUUID().toString().replace("-", ""); // Bỏ dấu gạch ngang

        // Cắt bớt nếu dài hơn yêu cầu, hoặc lặp lại để đủ độ dài
        if (uuid.length() < length) {
            // Trường hợp hiếm, nhưng để đảm bảo đủ độ dài
            StringBuilder sb = new StringBuilder(uuid);
            while (sb.length() < length) {
                sb.append(UUID.randomUUID().toString().replace("-", ""));
            }
            uuid = sb.toString();
        }

        return uuid.substring(0, length).toUpperCase(); // Trả về số ký tự yêu cầu, in hoa
    }

    // Các phương thức tiện í
}
