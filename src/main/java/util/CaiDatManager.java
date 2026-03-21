package util;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class CaiDatManager {
    private static final String FILE_NAME = "config.properties";
    private static Properties props = new Properties();

    // 1. Phương thức TẢI (Load) cấu hình
    public static String loadNgonNgu() {
        try (FileInputStream fis = new FileInputStream(FILE_NAME)) {
            props.load(fis);
            // Mặc định là Tiếng Việt nếu chưa có
            return props.getProperty("ngon_ngu_he_thong", "Tiếng Việt");
        } catch (IOException e) {
            // Nếu file không tồn tại, trả về giá trị mặc định
            return "Tiếng Việt";
        }
    }

    // 2. Phương thức LƯU (Save) cấu hình
    public static void saveNgonNgu(String ngonNgu) {
        try {
            // Đọc lại file hiện tại để không mất các cài đặt khác
            try (FileInputStream fis = new FileInputStream(FILE_NAME)) {
                props.load(fis);
            } catch (IOException ignored) {
                // Bỏ qua nếu file không tồn tại
            }
            
            // Lưu giá trị mới
            props.setProperty("ngon_ngu_he_thong", ngonNgu);

            // Ghi file
            try (FileOutputStream fos = new FileOutputStream(FILE_NAME)) {
                props.store(fos, "System Configuration");
                System.out.println("Đã lưu ngôn ngữ: " + ngonNgu);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}