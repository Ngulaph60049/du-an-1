/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao.impl;

import java.util.List;
import entity.SanPham_Hoang;

/**
 *
 * @author ADMIN
 */
public interface SanPhamDAO_Hoang extends CrudDAO_Hoang<SanPham_Hoang, String> {
    List<SanPham_Hoang> findByKeyword(String name);
}
