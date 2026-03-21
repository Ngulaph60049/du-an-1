package dao.impl;

import entity.KieuKhoa_Hoang;
import java.util.List;
import util.XQuery_Hoang;

public class KieuKhoaDAO_Hoang {

    public List<KieuKhoa_Hoang> selectAll() {
        return XQuery_Hoang.getBeanList(KieuKhoa_Hoang.class, "SELECT * FROM kieu_khoa");
    }
}
