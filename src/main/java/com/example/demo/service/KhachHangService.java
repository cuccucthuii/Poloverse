package com.example.demo.service;

import com.example.demo.dto.KhachHang.KhachHangRequest;
import com.example.demo.dto.KhachHang.KhachHangResponse;
import com.example.demo.entity.KhachHang;

import java.util.List;

public interface KhachHangService {
    List<KhachHang> getAllKhachHang();
    KhachHangResponse createKhachHang(KhachHangRequest khachHangRequest);
}
