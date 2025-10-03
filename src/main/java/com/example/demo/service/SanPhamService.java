package com.example.demo.service;

import com.example.demo.dto.SanPham.SanPhamRequest;
import com.example.demo.dto.SanPham.SanPhamResponse;
import com.example.demo.entity.SanPham;

import java.util.List;

public interface SanPhamService {
    List<SanPhamResponse> getAllSanPham();
    SanPhamResponse createSanPham(SanPhamRequest sanPhamRequest);
    SanPhamResponse updateSanPham(SanPhamRequest sanPhamRequest, Integer id);
    void deleteSanPham(Integer id);
}
