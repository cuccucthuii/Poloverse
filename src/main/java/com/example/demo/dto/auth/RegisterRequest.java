package com.example.demo.dto.auth;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.sql.Timestamp;

@Data
public class RegisterRequest {
    @NotBlank(message = "username does not null")
    private String username;
    @NotBlank(message = "password does not null")
    private String password;
    @NotBlank(message = "role does not null")
    private String role;
    // insert Customer
    @NotBlank(message = "email does not null")
    private String email;
    @NotBlank(message = "SoDienThoai does not null")
    private String soDienThoai;
    @NotBlank(message = "DiaChi does not null")
    private String diaChi;


}
