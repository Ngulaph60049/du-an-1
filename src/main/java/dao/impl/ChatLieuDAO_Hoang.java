package dao.impl;

import entity.ChatLieu_Hoang;
import java.util.List;
import util.XQuery_Hoang;
import dao.impl.CrudDAO_Hoang;
public class ChatLieuDAO_Hoang {
    public List<ChatLieu_Hoang> selectAll() {
        String sql = "SELECT * FROM chat_lieu";
        return XQuery_Hoang.getBeanList(ChatLieu_Hoang.class, sql);
    }
}
