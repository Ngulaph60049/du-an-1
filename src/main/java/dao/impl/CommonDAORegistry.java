/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao.impl;

import entity.*;

/**
 *
 * @author ADMIN
 */
public class CommonDAORegistry {

    public static final BaseDAO<ThuongHieu> thuongHieuDAO = new BaseDAO<>(ThuongHieu.class);
    public static final BaseDAO<ChatLieu> chatLieuDAO = new BaseDAO<>(ChatLieu.class);
    public static final BaseDAO<KichCo> kichCoDAO = new BaseDAO<>(KichCo.class);
    public static final BaseDAO<MauSac> mauSacDAO = new BaseDAO<>(MauSac.class);
    public static final BaseDAO<KieuDang> kieuDangDAO = new BaseDAO<>(KieuDang.class);
    public static final BaseDAO<KieuKhoa> kieuKhoaDAO = new BaseDAO<>(KieuKhoa.class);
    public static final BaseDAO<CongDung> congDungDAO = new BaseDAO<>(CongDung.class);

    private CommonDAORegistry() {
        // Ngăn không cho khởi tạo từ bên ngoài
    }
}
