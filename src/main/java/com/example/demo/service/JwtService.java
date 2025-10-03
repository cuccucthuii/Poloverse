package com.example.demo.service;

import com.example.demo.entity.TaiKhoan;

public interface JwtService {
    String generateAccessToken(TaiKhoan taiKhoan);
    String generateRefreshToken(TaiKhoan taiKhoan);
    boolean validateToken(String token);
    String extractUsername(String token);
}
