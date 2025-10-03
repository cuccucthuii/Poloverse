package com.example.demo.dto.SanPham;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Timestamp;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SanPhamResponse {
    private Integer maSP;
    private String tenSP;
    private String moTa;
    private Double giaGoc;
    private String trangThai;
    private Timestamp ngayTao;

}
