package com.example.demo.dto.KhachHang;

import com.example.demo.entity.TaiKhoan;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class KhachHangResponse {
    private Integer maKH;
    private Integer maTaiKhoan;
    private String hoTen;
    private String email;
    private String soDienThoai;
    private String diaChi;
    private String ngayDangKy;
    private String trangThai;
    private Integer taiKhoan;
}
