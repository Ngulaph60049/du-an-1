/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package dao.impl;

import entity.NhanVien;
import java.util.List;

/**
 *
 * @author Administrator
 */
public interface NhanVien_DAO extends CrudDAO<NhanVien, String>{
    List<NhanVien> findByName(String name);
}
