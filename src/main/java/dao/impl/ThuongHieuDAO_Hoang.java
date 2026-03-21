package dao.impl;
import entity.ThuongHieu_Hoang;
import java.util.List;
import util.XQuery_Hoang;

public class ThuongHieuDAO_Hoang {
    public List<ThuongHieu_Hoang> selectAll() {
        String sql = "SELECT * FROM thuong_hieu";
        return XQuery_Hoang.getBeanList(ThuongHieu_Hoang.class, sql);
    }
}