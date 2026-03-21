package dao.impl;

import entity.KichCo;
import java.util.List;
import util.XQuery;

// Lớp DAO này cũng sử dụng XQuery để đơn giản hóa việc truy vấn
public class KichCoDAO {
    
    // Câu lệnh SQL chuẩn
    private final String SELECT_ALL_SQL = "SELECT ma_kich_co, ten_kich_co FROM KichCo";
    private final String SELECT_BY_ID_SQL = SELECT_ALL_SQL + " WHERE ma_kich_co = ?";

    // -----------------------------------------------------
    // PHƯƠNG THỨC TRUY VẤN
    // -----------------------------------------------------

    /**
     * Lấy tất cả Kích cỡ từ cơ sở dữ liệu.
     * @return Danh sách các đối tượng KichCo.
     */
    public List<KichCo> findAll() {
        // Gọi XQuery để tự động ánh xạ list kết quả
        return XQuery.getBeanList(KichCo.class, SELECT_ALL_SQL);
    }
    
    /**
     * Tìm kiếm Kích cỡ theo Mã kích cỡ.
     */
    public KichCo findById(String maKichCo) {
        // Gọi XQuery để tự động ánh xạ 1 đối tượng
        return XQuery.getSingleBean(KichCo.class, SELECT_BY_ID_SQL, maKichCo);
    }
    
    // NOTE: Tương tự, có thể thêm INSERT, UPDATE, DELETE sử dụng XJdbc.executeUpdate()
}