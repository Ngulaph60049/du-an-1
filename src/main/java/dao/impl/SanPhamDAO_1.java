/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao.impl;

import java.util.List;
import entity.SanPham;

/**
 *
 * @author ADMIN
 */
public interface SanPhamDAO_1 extends CrudDAO<SanPham, String> {
    List<SanPham> findByKeyword(String name);
}
