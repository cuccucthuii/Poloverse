package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "chitietsanpham")
public class ChiTietSanPham {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "mactsp")
    private Integer maCTSP;
    @Column(name = "soluongton")
    private Integer soLuongTon;
    @Column(name = "giaban")
    private Double giaBan;

    @JoinColumn(name = "mamau")
    @ManyToOne(fetch = FetchType.LAZY)
    private MauSac mauSac;
    @JoinColumn(name = "masize")
    @ManyToOne(fetch = FetchType.LAZY)
    private KichCo kichCo;
    @JoinColumn(name = "masp")
    @ManyToOne(fetch = FetchType.LAZY)
    private SanPham sanPham;

}
