/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package dao.impl;

import entity.NhanVien_Hoang;
import java.util.List;

/**
 *
 * @author Administrator
 */
public interface NhanVien_DAO_Hoang extends CrudDAO_Hoang<NhanVien_Hoang, String> {

    List<NhanVien_Hoang> findByName(String name);

    boolean isTaiKhoanTonTai(String taiKhoan);

    boolean isMaNhanVienTonTai(String maNV);
}
