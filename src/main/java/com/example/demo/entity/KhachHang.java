package com.example.demo.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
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
@Table(name = "khachhang")
public class KhachHang {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "makh")
    private Integer maKH;
    @Column(name = "hoten")
    private String hoTen;
    @Column(name = "email")
    private String email;
    @Column(name = "sodienthoai")
    private String soDienThoai;
    @Column(name = "diachi")
    private String diaChi;
    @Column(name = "ngaydangky")
    private Timestamp ngayDangKy;
    @Column(name = "trangthai")
    private String trangThai;

    @JoinColumn(name = "userid")
    @OneToOne
    @JsonIgnore
    private TaiKhoan taiKhoan;

    @PrePersist
    public void prePersist() {
        Timestamp now = new Timestamp(System.currentTimeMillis());
        this.ngayDangKy = now;
    }
}
