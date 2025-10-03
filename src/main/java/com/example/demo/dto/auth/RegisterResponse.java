package com.example.demo.dto.auth;

import lombok.Data;

import java.sql.Timestamp;

@Data
public class RegisterResponse {
    private String email;
    private String trangThai;
    private Timestamp createdAt;
}
