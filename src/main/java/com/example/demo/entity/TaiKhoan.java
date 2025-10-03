package com.example.demo.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.sql.Timestamp;
import java.util.Collection;
import java.util.List;

@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table( name = "taikhoan")
public class TaiKhoan implements UserDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(name = "username")
    private String username;
    @Column(name = "password")
    private String password;
    @Column(name = "role")
    private String role;
    @Column(name = "createdat", updatable = false, insertable = false)
    @CreationTimestamp
    private Timestamp createdAt;
    @Column(name = "updatedat")
    private Timestamp updatedAt;

    @OneToOne(mappedBy = "taiKhoan")
    private KhachHang khachHang;
    @OneToOne(mappedBy = "taiKhoan")
    private NhanVien nhanVien;

    @PrePersist
    public void prePresist(){
        Timestamp now = new Timestamp(System.currentTimeMillis());
        this.createdAt = now;
//        this.updatedAt = now;
    }

    @PreUpdate
    public void preUpdate(){
        Timestamp now = new Timestamp(System.currentTimeMillis());
        this.updatedAt = now;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(() -> "ROLE_" + this.role);
    }
}
