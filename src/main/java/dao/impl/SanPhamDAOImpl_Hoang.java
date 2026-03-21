package dao.impl;

import entity.SanPham_Hoang;
import java.util.List;
import util.XJdbc_Hoang;
import util.XQuery_Hoang; 

public class SanPhamDAOImpl_Hoang implements SanPhamDAO_Hoang {

   
    private final String SQL_SELECT_ALL = "SELECT * FROM san_pham";
    private final String SQL_SELECT_BY_ID = "SELECT * FROM san_pham WHERE ma_san_pham = ?";
    private final String SQL_INSERT = "INSERT INTO san_pham (ma_san_pham, ten_san_pham, ma_thuong_hieu, ma_chat_lieu, gia_ban_le, hinh_anh) VALUES (?, ?, ?, ?, ?, ?)";
    private final String SQL_UPDATE = "UPDATE san_pham SET ten_san_pham = ?, ma_thuong_hieu = ?, ma_chat_lieu = ?, gia_ban_le = ?, hinh_anh = ? WHERE ma_san_pham = ?";
    private final String SQL_DELETE = "DELETE FROM san_pham WHERE ma_san_pham = ?";

    @Override
    public SanPham_Hoang create(SanPham_Hoang entity) {
        XJdbc_Hoang.executeUpdate(SQL_INSERT,
                entity.getMaSanPham(),
                entity.getTenSanPham(),
                entity.getMaThuongHieu(),
                entity.getMaChatLieu(),
                entity.getGiaBanLe(),
                entity.getHinhAnh()
        );
        return entity;
    }

    @Override
    public void update(SanPham_Hoang entity) {
        XJdbc_Hoang.executeUpdate(SQL_UPDATE,
                entity.getTenSanPham(),
                entity.getMaThuongHieu(),
                entity.getMaChatLieu(),
                entity.getGiaBanLe(),
                entity.getHinhAnh(),
                entity.getMaSanPham()
        );
    }

    @Override
    public void deleteById(String id) {
        XJdbc_Hoang.executeUpdate(SQL_DELETE, id);
    }

    @Override
    public List<SanPham_Hoang> findAll() {
        // XQuery tự động ánh xạ cột SQL vào Entity (nhờ tên biến khớp nhau hoặc alias)
        return XQuery_Hoang.getBeanList(SanPham_Hoang.class, SQL_SELECT_ALL);
    }

    @Override
    public SanPham_Hoang findById(String id) {
        return XQuery_Hoang.getSingleBean(SanPham_Hoang.class, SQL_SELECT_BY_ID, id);
    }

    @Override
    public List<SanPham_Hoang> findByKeyword(String keyword) {
        String sql = "SELECT * FROM san_pham WHERE ten_san_pham LIKE ?";
        return XQuery_Hoang.getBeanList(SanPham_Hoang.class, sql, "%" + keyword + "%");
    }
    
    // Hàm này giữ nguyên vì XQuery chưa hỗ trợ count trực tiếp (dù có thể dùng getSingleValue)
    public boolean isMaSanPhamTonTai(String ma) {
        String sql = "SELECT COUNT(*) FROM san_pham WHERE ma_san_pham = ?";
        Object result = XJdbc_Hoang.getValue(sql, ma);
        return result != null && Integer.parseInt(result.toString()) > 0;
    }
    
 public java.util.List<entity.SanPham_Hoang> findByCriteria(String tuKhoa, String maThuongHieu) {
        StringBuilder sql = new StringBuilder("SELECT * FROM san_pham WHERE ten_san_pham LIKE ?");
        java.util.List<Object> params = new java.util.ArrayList<>();
        params.add("%" + tuKhoa + "%");
        if (maThuongHieu != null && !maThuongHieu.isEmpty()) {
            sql.append(" AND ma_thuong_hieu = ?");
            params.add(maThuongHieu);
        }
        
        // DÒNG ĐÃ SỬA LỖI: Gọi XQuery_Hoang
        return util.XQuery_Hoang.getBeanList(entity.SanPham_Hoang.class, sql.toString(), params.toArray());
    }
}