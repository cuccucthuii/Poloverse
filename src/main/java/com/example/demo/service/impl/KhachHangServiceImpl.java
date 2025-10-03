package com.example.demo.service.impl;

import com.example.demo.dto.KhachHang.KhachHangRequest;
import com.example.demo.dto.KhachHang.KhachHangResponse;
import com.example.demo.entity.KhachHang;
import com.example.demo.mapper.KhachHangMapper;
import com.example.demo.repository.KhachHangRepository;
import com.example.demo.service.KhachHangService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class KhachHangServiceImpl implements KhachHangService {
    private final KhachHangRepository khachHangRepository;
    private final KhachHangMapper khachHangMapper;

    @Override
    public List<KhachHang> getAllKhachHang() {
        return khachHangRepository.findAll();
    }

    @Override
    public KhachHangResponse createKhachHang(KhachHangRequest khachHangRequest) {

        KhachHang khachHang = khachHangMapper.toEntity(khachHangRequest);

        KhachHang saved = khachHangRepository.save(khachHang);

        return khachHangMapper.toDto(saved);
    }
}
