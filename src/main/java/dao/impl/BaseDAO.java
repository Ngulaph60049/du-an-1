/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao.impl;
import java.util.List;
import util.*;
/**
 *
 * @author ADMIN
 */
public class BaseDAO<T> {
    private final Class<T> clazz;

    public BaseDAO(Class<T> clazz) {
        this.clazz = clazz;
    }

    public T create(String sqlInsert, Object... args) {
        XJdbc.executeUpdate(sqlInsert, args);
        return (T) args[0]; // giả định args[0] là entity hoặc ID
    }

    public void update(String sqlUpdate, Object... args) {
        XJdbc.executeUpdate(sqlUpdate, args);
    }

    public void deleteById(String sqlDelete, Object id) {
        XJdbc.executeUpdate(sqlDelete, id);
    }

    public List<T> findAll(String sqlSelectAll) {
        return XQuery.getBeanList(clazz, sqlSelectAll);
    }

    public T findById(String sqlSelectById, Object id) {
        return XQuery.getSingleBean(clazz, sqlSelectById, id);
    }
}

