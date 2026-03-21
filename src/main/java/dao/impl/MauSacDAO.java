package dao.impl;

import entity.MauSac;
import java.util.List;
import util.XJdbc;
import util.XQuery;

// Lớp DAO này không cần xử lý JDBC thủ công nữa, mà chỉ cần gọi XQuery
public class MauSacDAO {
    
    // Câu lệnh SQL chuẩn
    private final String SELECT_ALL_SQL = "SELECT ma_mau, ten_mau FROM MauSac";
    private final String SELECT_BY_ID_SQL = SELECT_ALL_SQL + " WHERE ma_mau = ?";
    
    // -----------------------------------------------------
    // PHƯƠNG THỨC TRUY VẤN
    // -----------------------------------------------------

    /**
     * Lấy tất cả Màu sắc từ cơ sở dữ liệu.
     * @return Danh sách các đối tượng MauSac.
     */
    public List<MauSac> findAll() {
        // Gọi XQuery để tự động ánh xạ list kết quả
        return XQuery.getBeanList(MauSac.class, SELECT_ALL_SQL);
    }
    
    /**
     * Tìm kiếm Màu sắc theo Mã màu.
     */
    public MauSac findById(String maMau) {
        // Gọi XQuery để tự động ánh xạ 1 đối tượng
        return XQuery.getSingleBean(MauSac.class, SELECT_BY_ID_SQL, maMau);
    }
    
    // NOTE: Cần thêm các phương thức INSERT, UPDATE, DELETE nếu cần thao tác CSDL.
    // Ví dụ:
    /*
    public int insert(MauSac entity) {
        String sql = "INSERT INTO MauSac (ma_mau, ten_mau) VALUES (?, ?)";
        return XJdbc.executeUpdate(sql, entity.getMaMau(), entity.getTenMau());
    }
    */
}