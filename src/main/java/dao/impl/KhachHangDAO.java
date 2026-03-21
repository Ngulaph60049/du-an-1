package dao.impl;

import entity.KhachHang;
import entity.KhachHangEntity;
import java.sql.Connection;
import util.XJdbc;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date; // Import để xử lý java.util.Date sang java.sql.Date
import java.sql.PreparedStatement;
import java.util.ArrayList;
import java.util.List;
import util.DBConnection;

public class KhachHangDAO {
    
    // SQLs
    private final String SELECT_BY_SDT = "SELECT * FROM khach_hang WHERE so_dien_thoai = ?";
    private final String SELECT_BY_MA = "SELECT * FROM khach_hang WHERE ma_khach_hang = ?";
    
    // 🔥 CẬP NHẬT SQL INSERT ĐẦY ĐỦ CÁC CỘT BỔ SUNG:
    private final String INSERT = 
        "INSERT INTO khach_hang (ma_khach_hang, ten_khach_hang, so_dien_thoai, diem_tich_luy, gioi_tinh, ngay_sinh, dia_chi, thu_dien_tu) " + 
        "VALUES (?, ?, ?, ?, ?, ?, ?, ?)"; 
    
    private final String GET_LAST_MAKH = "SELECT TOP 1 ma_khach_hang FROM khach_hang WHERE ma_khach_hang NOT LIKE 'KL%' ORDER BY ma_khach_hang DESC"; 
    // Thay đổi: Bỏ qua 'KL000' khi tìm mã cuối cùng

    /**
     * Ánh xạ ResultSet thành đối tượng KhachHang.
     */
    private KhachHang mapResultSetToKhachHang(ResultSet rs) throws SQLException {
        KhachHang kh = new KhachHang();
        // Ánh xạ các cột chính
        kh.setMaKhachHang(rs.getString("ma_khach_hang"));
        kh.setTenKhachHang(rs.getString("ten_khach_hang"));
        kh.setSoDienThoai(rs.getString("so_dien_thoai"));
        kh.setDiemTichLuy(rs.getInt("diem_tich_luy"));
        
        // 🔥 Ánh xạ các cột bổ sung
        kh.setGioiTinh(rs.getString("gioi_tinh"));
        kh.setNgaySinh(rs.getDate("ngay_sinh")); // Sử dụng getDate()
        kh.setDiaChi(rs.getString("dia_chi"));
        kh.setEmail(rs.getString("thu_dien_tu"));
        
        return kh;
    }

    /**
     * Phương thức tự động sinh Mã Khách hàng.
     * @return Mã Khách hàng mới (ví dụ: KH0001).
     */
    public String generateNewMaKH() {
        String lastMaKH = XJdbc.getValue(GET_LAST_MAKH);
        
        if (lastMaKH == null || lastMaKH.trim().isEmpty()) {
            return "KH0001";
        }
        
        String prefix = lastMaKH.substring(0, 2); 
        try {
            int number = Integer.parseInt(lastMaKH.substring(2)) + 1;
            // Đảm bảo mã có 4 chữ số sau prefix (ví dụ: KH0001)
            return prefix + String.format("%04d", number); 
        } catch (NumberFormatException e) {
            System.err.println("Lỗi format mã khách hàng: " + lastMaKH);
            return "KH9999"; 
        }
    }
    
    /**
     * Thêm một Khách hàng mới vào CSDL.
     * @param kh Đối tượng KhachHang.
     * @return Số dòng bị ảnh hưởng (1 nếu thành công).
     */
    public int insert(KhachHang kh) {
        // 1. Sinh Mã Khách hàng trước khi insert
        kh.setMaKhachHang(generateNewMaKH()); 
        
        // 2. Thực thi INSERT với các tham số đầy đủ
        return XJdbc.executeUpdate(INSERT,
                kh.getMaKhachHang(),
                kh.getTenKhachHang(),
                kh.getSoDienThoai(),
                kh.getDiemTichLuy() != null ? kh.getDiemTichLuy() : 0, // Đảm bảo không null
                kh.getGioiTinh(),
                kh.getNgaySinh() != null ? new Date(kh.getNgaySinh().getTime()) : null, // Chuyển java.util.Date sang java.sql.Date
                kh.getDiaChi(),
                kh.getEmail()
        );
    }
    
    /**
     * Tìm Khách hàng bằng Số điện thoại.
     * @param soDienThoai SĐT cần tìm.
     * @return Đối tượng KhachHang hoặc null nếu không tìm thấy.
     */
    public KhachHang findBySdt(String soDienThoai) { 
        // ... (Giữ nguyên logic truy vấn SELECT_BY_SDT) ...
        try (ResultSet rs = XJdbc.executeQuery(SELECT_BY_SDT, soDienThoai)) {
            if (rs.next()) {
                return mapResultSetToKhachHang(rs);
            }
            return null;
        } catch (SQLException ex) {
            System.err.println("Lỗi khi truy vấn khách hàng theo SĐT: " + ex.getMessage());
            return null;
        }
    }

    /**
     * Tìm Khách hàng bằng Mã Khách hàng.
     * @param maKH Mã khách hàng cần tìm.
     * @return Đối tượng KhachHang hoặc null nếu không tìm thấy.
     */
    public KhachHang findByMa(String maKH) { 
        // ... (Giữ nguyên logic truy vấn SELECT_BY_MA) ...
        try (ResultSet rs = XJdbc.executeQuery(SELECT_BY_MA, maKH)) {
            if (rs.next()) {
                return mapResultSetToKhachHang(rs);
            }
            return null;
        } catch (SQLException ex) {
            System.err.println("Lỗi khi truy vấn khách hàng theo Mã: " + ex.getMessage());
            return null;
        }
    }
    
     public List<KhachHangEntity> selectAll() {
        List<KhachHangEntity> list = new ArrayList<>();
        String sql = "SELECT * FROM khach_hang";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                KhachHangEntity kh = new KhachHangEntity(
                        rs.getString("ma_khach_hang"),
                        rs.getNString("ten_khach_hang"),
                        rs.getNString("gioi_tinh"),
                        rs.getDate("ngay_sinh"),
                        rs.getString("so_dien_thoai"),
                        rs.getString("thu_dien_tu"),
                        rs.getNString("dia_chi"),
                        rs.getInt("diem_tich_luy")
                );
                list.add(kh);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean insert(KhachHangEntity kh) {
        String sql = """
            INSERT INTO khach_hang
            (ma_khach_hang, ten_khach_hang, gioi_tinh, ngay_sinh,
             so_dien_thoai, thu_dien_tu, dia_chi, diem_tich_luy)
            VALUES (?,?,?,?,?,?,?,?)
            """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, kh.getMaKH());
            ps.setNString(2, kh.getTenKH());
            ps.setNString(3, kh.getGioiTinh());
            ps.setDate(4, kh.getNgaySinh() == null ? null : new java.sql.Date(kh.getNgaySinh().getTime()));
            ps.setString(5, kh.getSoDienThoai());
            ps.setString(6, kh.getThuDienTu());
            ps.setNString(7, kh.getDiaChi());
            ps.setInt(8, kh.getDiemTichLuy());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean update(KhachHangEntity kh) {
        String sql = """
            UPDATE khach_hang
            SET ten_khach_hang=?, gioi_tinh=?, ngay_sinh=?, 
                so_dien_thoai=?, thu_dien_tu=?, dia_chi=?, diem_tich_luy=?
            WHERE ma_khach_hang=?
            """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setNString(1, kh.getTenKH());
            ps.setNString(2, kh.getGioiTinh());
            ps.setDate(3, kh.getNgaySinh() == null ? null : new java.sql.Date(kh.getNgaySinh().getTime()));
            ps.setString(4, kh.getSoDienThoai());
            ps.setString(5, kh.getThuDienTu());
            ps.setNString(6, kh.getDiaChi());
            ps.setInt(7, kh.getDiemTichLuy());
            ps.setString(8, kh.getMaKH());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean delete(String maKH) {
        String sql = "DELETE FROM khach_hang WHERE ma_khach_hang=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, maKH);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

  public List<KhachHangEntity> search(String keyword) {
    List<KhachHangEntity> list = new ArrayList<>();
    String sql = """
        SELECT * FROM khach_hang
        WHERE ma_khach_hang LIKE ?
           OR ten_khach_hang LIKE ?
           OR so_dien_thoai LIKE ?
        """;

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        String kw = "%" + keyword + "%";
        ps.setString(1, kw);
        ps.setNString(2, kw);
        ps.setString(3, kw);

        try (ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                KhachHangEntity kh = new KhachHangEntity(
                        rs.getString("ma_khach_hang"),
                        rs.getNString("ten_khach_hang"),
                        rs.getNString("gioi_tinh"),
                        rs.getDate("ngay_sinh"),
                        rs.getString("so_dien_thoai"),
                        rs.getString("thu_dien_tu"),
                        rs.getNString("dia_chi"),
                        rs.getInt("diem_tich_luy")
                );
                list.add(kh);
            }
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return list;
}
    // Các phương thức khác (Ví dụ: update, findAll)
}