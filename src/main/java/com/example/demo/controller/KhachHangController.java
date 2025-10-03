package com.example.demo.controller;

import com.example.demo.dto.KhachHang.KhachHangRequest;
import com.example.demo.dto.KhachHang.KhachHangResponse;
import com.example.demo.entity.KhachHang;
import com.example.demo.service.KhachHangService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/khach-hang")
public class KhachHangController {
    private final KhachHangService khachHangService;

    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllKhachHang() {
        List<KhachHang> khachHangResponse = khachHangService.getAllKhachHang();
        Map<String, Object> map = new HashMap<>();
        map.put("Message", "Lấy thông tin khách hàng thành công");
        map.put("khachHangResponse", khachHangResponse);
        return ResponseEntity.ok(map);
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> createKhachHang(@RequestBody KhachHangRequest khachHangRequest) {
        KhachHangResponse khachHangResponse = khachHangService.createKhachHang(khachHangRequest);
        Map<String, Object> map = new HashMap<>();
        map.put("Message", "Thêm thông tin khách hàng thành công");
        map.put("Data", khachHangResponse);
        return ResponseEntity.ok(map);
    }
}
