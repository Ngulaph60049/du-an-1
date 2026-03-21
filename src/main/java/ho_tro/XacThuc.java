package ho_tro;

import entity.NhanVien_Vanh;

/**
 * Lớp tĩnh dùng để lưu thông tin người dùng đang đăng nhập (Session)
 */
public class XacThuc {
  // Biến instance để lưu trữ thông tin người dùng đã đăng nhập.
    // Dùng static để duy trì trạng thái xuyên suốt ứng dụng.
    private static NhanVien_Vanh user = null; 

    /**
     * Thiết lập người dùng đăng nhập.
     * @param nv Đối tượng NhanVien sau khi đăng nhập thành công.
     */
    public static void login(NhanVien_Vanh nv) {
        XacThuc.user = nv;
    }

    /**
     * Đăng xuất khỏi hệ thống.
     */
    public static void logout() {
        XacThuc.user = null;
    }

    /**
     * Kiểm tra xem người dùng đã đăng nhập chưa.
     * @return true nếu user != null, ngược lại là false.
     */
    public static boolean isLoggedIn() {
        return XacThuc.user != null;
    }

    /**
     * Lấy đối tượng NhanVien đang đăng nhập.
     * 💡 LƯU Ý: Phải kiểm tra Auth.isLoggedIn() trước khi gọi phương thức này 
     * để tránh NullPointerException.
     * @return Đối tượng NhanVien, hoặc null nếu chưa đăng nhập.
     */
    public static NhanVien_Vanh user() {
        return XacThuc.user;
    }
    
    // --- CÁC PHƯƠNG THỨC TIỆN ÍCH KHÁC ---

    /**
     * Lấy Mã Nhân viên đang đăng nhập (tiện lợi cho việc tạo Hóa đơn).
     * @return Mã nhân viên (String) hoặc null nếu chưa đăng nhập.
     */
    public static String getMaNhanVien() {
        if (isLoggedIn()) {
            // Giả định NhanVien có phương thức getMaNhanVien()
            return XacThuc.user.getMaNhanVien(); 
        }
        return null;
    }
    
    
    public static String getTenNhanVien() {
        if (isLoggedIn()) {
            // Giả định NhanVien_Vanh có phương thức getTenNhanVien()
            return XacThuc.user.getTenNhanVien(); 
        }
        return null;
    }
    /**
     * Kiểm tra xem người dùng có phải là quản lý (Administrator) không.
     * @return true nếu người dùng có vai trò là quản lý.
     */
    public static boolean isManager() {
        if (isLoggedIn()) {
            // Giả định NhanVien có phương thức getVaiTro() trả về String (Ví dụ: "Quản lý", "Nhân viên")
            // Hoặc có trường isManager()
            return XacThuc.user.getChucVu().equalsIgnoreCase("Quản lý"); 
        }
        return false;
    }
}