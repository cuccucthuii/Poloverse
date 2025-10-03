package com.example.demo.controller;

import com.example.demo.dto.auth.RegisterRequest;
import com.example.demo.dto.auth.RegisterResponse;
import com.example.demo.dto.auth.UserRequest;
import com.example.demo.dto.auth.UserResponse;
import com.example.demo.entity.TaiKhoan;
import com.example.demo.service.TaiKhoanService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class TaiKhoanController {

    private final TaiKhoanService taiKhoanService;

    @PostMapping("/register")
    public ResponseEntity<Map<String, Object>> register(@RequestBody RegisterRequest taiKhoan){
        RegisterResponse registerResponse = taiKhoanService.register(taiKhoan);
        Map<String,Object> map = new HashMap<>();
        map.put("message","Khách hàng đăng ký tài khoản thành công!");
        map.put("data",registerResponse);
        return ResponseEntity.ok(map);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Map<String, Object>> update(@PathVariable Integer id,@RequestBody UserRequest userRequest){
        UserResponse userResponse = taiKhoanService.updateUser(userRequest, id);
        Map<String,Object> map = new HashMap<>();
        map.put("message","Khách hàng cập nhật tài khoản thành công!");
        map.put("data",userResponse);
        return ResponseEntity.ok(map);
    }

    @GetMapping("/get-by-id/{id}")
    public ResponseEntity<Map<String, Object>> getById(@PathVariable Integer id){
        UserResponse taiKhoan = taiKhoanService.getTaiKhoanById(id);
        Map<String,Object> map = new HashMap<>();
        map.put("message","Khách hàng lấy thông tin tài khoản thành công!");
        map.put("data",taiKhoan);
        return ResponseEntity.ok(map);
    }



}
