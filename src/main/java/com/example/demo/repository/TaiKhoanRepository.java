package com.example.demo.repository;

import com.example.demo.entity.TaiKhoan;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TaiKhoanRepository extends JpaRepository<TaiKhoan,Integer> {
    boolean existsByUsername(String username);

    Optional<TaiKhoan> findByUsername(String username);
}
