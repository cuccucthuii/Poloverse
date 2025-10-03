package com.example.demo.dto.ChiTietSanPham;

import com.example.demo.entity.KichCo;
import com.example.demo.entity.MauSac;
import com.example.demo.entity.SanPham;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CTSPResponse {
    private Integer maCTSP;
    private Integer soLuongTon;
    private Double giaBan;
    private String tenMau;
    private String tenSize;
    private String tenSP;
}
