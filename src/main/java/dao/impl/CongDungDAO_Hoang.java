package dao.impl;
import entity.CongDung_Hoang; 
import java.util.List;
import util.XQuery_Hoang;

public class CongDungDAO_Hoang {
    public List<CongDung_Hoang> selectAll() {
        return XQuery_Hoang.getBeanList(CongDung_Hoang.class, "SELECT * FROM cong_dung");
    }
}