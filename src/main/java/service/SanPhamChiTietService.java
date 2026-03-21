/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import dao.impl.SanPhamChiTietDAO;

/**
 *
 * @author Lenovo
 */
public class SanPhamChiTietService {
    private SanPhamChiTietDAO spctDAO = new SanPhamChiTietDAO();

    /**
     * Giảm số lượng tồn kho và ném ngoại lệ nếu tồn kho không đủ.
     * @param maSPCT Mã Sản phẩm Chi tiết.
     * @param soLuongTru Số lượng cần trừ đi (thường là 1 khi click).
     * @throws Exception nếu số lượng cập nhật (trả về) là 0 (tức là không đủ tồn kho).
     */
    public void giamSoLuongTon(String maSPCT, int soLuongTru) throws Exception {
        // 1. Thực hiện cập nhật DB (giảm so_luong_ton)
        // Phương thức này sẽ kiểm tra tồn kho >= số lượng trừ ngay trong SQL
        int updatedRows = spctDAO.updateSoLuongTon(maSPCT, soLuongTru);
        
        // 2. Kiểm tra kết quả
        if (updatedRows == 0) {
            // updatedRows = 0 có nghĩa là không đủ tồn kho hoặc mã SPCT không tồn tại
            throw new Exception("Lỗi tồn kho: Sản phẩm có mã " + maSPCT + " không đủ số lượng tồn để thêm vào giỏ hàng.");
        }
    }

   

    /**
     * 🔥 Phương thức bổ sung theo yêu cầu: Lấy số lượng tồn kho hiện tại.
     * @param maSPCT Mã Sản phẩm Chi tiết.
     * @return Số lượng tồn kho hiện tại (int).
     */
    public int getSoLuongTonHienTai(String maSPCT) {
        return spctDAO.getSoLuongTonByMa(maSPCT);
    }
    
    // Trong service/SanPhamChiTietService.java

// ... (sau getSoLuongTonHienTai)

    /**
     * Tăng số lượng tồn kho lên một lượng nhất định (Hoàn kho).
     * * @param maSPCT Mã Sản phẩm Chi tiết.
     * @param soLuongHoanLai Số lượng cần hoàn lại (luôn là số dương).
     * @return Số lượng bản ghi đã cập nhật (thường là 1).
     */
    public int tangSoLuongTon(String maSPCT, int soLuongHoanLai) {
        // Kiểm tra số lượng hoàn lại phải là số dương
        if (soLuongHoanLai <= 0) {
            System.err.println("Cảnh báo: Tăng tồn kho với số lượng <= 0. Thao tác bị bỏ qua.");
            return 0; 
        }
        
        // 🔥 Gọi phương thức update tồn kho trong DAO với số lượng là dương
        return spctDAO.updateSoLuongTonForRefund(maSPCT, soLuongHoanLai);
    }
}


