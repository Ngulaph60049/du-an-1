package dao.impl;
import entity.MauSac_Hoang; 
import java.util.List;
import util.XQuery_Hoang;

public class MauSacDAO_Hoang {
    public List<MauSac_Hoang> selectAll() {
        return XQuery_Hoang.getBeanList(MauSac_Hoang.class, "SELECT * FROM mau_sac");
    }
}