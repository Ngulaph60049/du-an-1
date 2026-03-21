/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao.impl;

import entity.SanPhamChiTiet_Hoang;
import java.util.List;

/**
 *
 * @author ADMIN
 */
public interface SanPhamChiTietDAO_Hoang extends CrudDAO_Hoang<SanPhamChiTiet_Hoang, String> {
    List<SanPhamChiTiet_Hoang> findByMaSanPham(String maSanPham);
}
