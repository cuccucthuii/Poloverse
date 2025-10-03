package com.example.demo.service;

import com.example.demo.dto.auth.RegisterRequest;
import com.example.demo.dto.auth.RegisterResponse;
import com.example.demo.dto.auth.UserRequest;
import com.example.demo.dto.auth.UserResponse;
import com.example.demo.entity.TaiKhoan;

public interface TaiKhoanService {
    RegisterResponse register(RegisterRequest registerRequest);
    UserResponse updateUser(UserRequest userRequest, Integer id);
    UserResponse getTaiKhoanById(Integer id);

}
