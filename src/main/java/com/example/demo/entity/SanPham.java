package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Timestamp;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@Entity
@Table(name = "sanpham")
public class SanPham {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "masp")
    private Integer maSP;
    @Column(name = "tensp")
    private String tenSP;
    @Column(name = "mota")
    private String moTa;
    @Column(name = "giagoc")
    private Double giaGoc;
    @Column(name = "trangthai")
    private String trangThai;
    @Column(name = "ngaytao")
    private Timestamp ngayTao;

    @PrePersist
    public void prePersist(){
        Timestamp now = new Timestamp(System.currentTimeMillis());
        this.ngayTao = now;
    }
}
