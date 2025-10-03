package com.example.demo.service.impl;

import com.example.demo.dto.SanPham.SanPhamRequest;
import com.example.demo.dto.SanPham.SanPhamResponse;
import com.example.demo.entity.SanPham;
import com.example.demo.mapper.SanPhamMapper;
import com.example.demo.repository.SanPhamRepository;
import com.example.demo.service.SanPhamService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SanPhamServiceImpl implements SanPhamService {
    private final SanPhamRepository sanPhamRepository;
    private final SanPhamMapper sanPhamMapper;

    @Override
    public List<SanPhamResponse> getAllSanPham() {

        return sanPhamRepository.findAll()
                .stream()
                .map(sanPhamMapper::toDTO)
                .toList();
    }

    @Override
    public SanPhamResponse createSanPham(SanPhamRequest sanPhamRequest) {
        // Lấy data từ Request xuống Entity
        SanPham sanPham = SanPham.builder()
                .tenSP(sanPhamRequest.getTenSP())
                .moTa(sanPhamRequest.getMoTa())
                .giaGoc(sanPhamRequest.getGiaGoc())
                .trangThai(sanPhamRequest.getTrangThai())
                .build();
        // Lưu data vào trong DB
        SanPham save = sanPhamRepository.save(sanPham);

        // Map lại data về response về cho người dùng
        return sanPhamMapper.toDTO(save);
    }

    @Override
    public SanPhamResponse updateSanPham(SanPhamRequest sanPhamRequest, Integer id) {
        SanPham sanPham = sanPhamRepository.findById(id).orElseThrow(() -> new RuntimeException("Không tìm thấy mã SP"));
        sanPham.setTenSP(sanPhamRequest.getTenSP());
        sanPham.setMoTa(sanPhamRequest.getMoTa());
        sanPham.setGiaGoc(sanPhamRequest.getGiaGoc());
        sanPham.setTrangThai(sanPhamRequest.getTrangThai());
        sanPhamRepository.save(sanPham);
        return sanPhamMapper.toDTO(sanPham);
    }

    @Override
    public void deleteSanPham(Integer id) {
        sanPhamRepository.deleteById(id);
    }
}
