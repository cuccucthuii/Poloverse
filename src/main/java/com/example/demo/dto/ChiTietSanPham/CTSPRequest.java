package com.example.demo.dto.ChiTietSanPham;

import com.example.demo.entity.KichCo;
import com.example.demo.entity.MauSac;
import com.example.demo.entity.SanPham;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CTSPRequest {
    private Integer soLuongTon;
    private Double giaBan;
    private Integer mauSac;
    private Integer kichCo;
    private Integer sanPham;
}
