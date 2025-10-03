package com.example.demo.dto.KhachHang;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Timestamp;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class KhachHangRequest {
    @NotBlank(message = "Not Null Data")
    private String hoTen;
    @NotBlank(message = "Not Null Data")
    private String email;
    @NotBlank(message = "Not Null Data")
    private String soDienThoai;
    @NotBlank(message = "Not Null Data")
    private String diaChi;
    @NotBlank(message = "Not Null Data")
    private String trangThai;
    private Integer taiKhoan;
}
