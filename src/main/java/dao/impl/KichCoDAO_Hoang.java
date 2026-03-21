package dao.impl;
import entity.KichCo_Hoang; 
import java.util.List;
import util.XQuery_Hoang;

public class KichCoDAO_Hoang {
    public List<KichCo_Hoang> selectAll() {
        return XQuery_Hoang.getBeanList(KichCo_Hoang.class, "SELECT * FROM kich_co");
    }
}