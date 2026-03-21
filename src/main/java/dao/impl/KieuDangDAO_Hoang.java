package dao.impl;

import entity.KieuDang_Hoang; 
import java.util.List;
import util.XQuery_Hoang;

public class KieuDangDAO_Hoang {

    public List<KieuDang_Hoang> selectAll() {
        return XQuery_Hoang.getBeanList(KieuDang_Hoang.class, "SELECT * FROM kieu_dang");
    }
}
