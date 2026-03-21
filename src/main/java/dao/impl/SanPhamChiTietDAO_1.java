/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao.impl;

import entity.SanPhamChiTiet;
import java.util.List;

/**
 *
 * @author ADMIN
 */
public interface SanPhamChiTietDAO_1 extends CrudDAO<SanPhamChiTiet, String> {
    List<SanPhamChiTiet> findByMaSanPham(String maSanPham);
}
