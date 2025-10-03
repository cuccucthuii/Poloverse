package com.example.demo.controller;

import com.example.demo.dto.SanPham.SanPhamRequest;
import com.example.demo.dto.SanPham.SanPhamResponse;
import com.example.demo.entity.SanPham;
import com.example.demo.service.SanPhamService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/san-pham")
@RequiredArgsConstructor
public class SanPhamController {
    private final SanPhamService sanPhamService;

    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllSanPhams() {
        List<SanPhamResponse> sp = sanPhamService.getAllSanPham();
        Map<String, Object> map = new HashMap<>();
        map.put("Message", "Lấy danh sách sản phẩm thành công");
        map.put("data", sp);
        return ResponseEntity.ok(map);
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> createSanPham(@RequestBody SanPhamRequest sanPhamRequest) {
        SanPhamResponse sanPham = sanPhamService.createSanPham(sanPhamRequest);
        Map<String, Object> map = new HashMap<>();
        map.put("Massage", "Thêm mới sản phẩm thành công");
        map.put("data", sanPham);
        return ResponseEntity.ok(map);
    }

    @PutMapping("{id}")
    public ResponseEntity<Map<String, Object>> updateSanPham(@RequestBody SanPhamRequest sanPhamRequest, @PathVariable Integer id) {
        SanPhamResponse sanPhamResponse = sanPhamService.updateSanPham(sanPhamRequest, id);
        Map<String, Object> map = new HashMap<>();
        map.put("Message", "Cập nhật thành công");
        map.put("data", sanPhamResponse);
        return ResponseEntity.ok(map);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Map<String, Object>> deleteSanPham(@PathVariable Integer id) {
        sanPhamService.deleteSanPham(id);
        Map<String, Object> map = new HashMap<>();
        map.put("message", "Xoá thành công!");
        return ResponseEntity.ok(map);
    }
}
