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
@Table(name = "nhanvien")
public class NhanVien {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "manv")
    private Integer maNV;
    @Column(name = "hoten")
    private String hoTen;
    @Column(name = "email")
    private String email;
    @Column(name = "sodienthoai")
    private String soDienThoai;
    @Column(name = "chucvu")
    private String chucVu;
    @Column(name = "trangthai")
    private String trangThai;

    @JoinColumn(name = "userid")
    @OneToOne
    private TaiKhoan taiKhoan;

}
