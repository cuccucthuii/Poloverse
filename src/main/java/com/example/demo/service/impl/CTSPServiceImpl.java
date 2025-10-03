package com.example.demo.service.impl;

import com.example.demo.dto.ChiTietSanPham.CTSPRequest;
import com.example.demo.dto.ChiTietSanPham.CTSPResponse;
import com.example.demo.entity.ChiTietSanPham;
import com.example.demo.entity.KichCo;
import com.example.demo.entity.MauSac;
import com.example.demo.entity.SanPham;
import com.example.demo.mapper.CTSPMapper;
import com.example.demo.repository.CTSPRepository;
import com.example.demo.repository.KichCoRepository;
import com.example.demo.repository.MauSacRepository;
import com.example.demo.repository.SanPhamRepository;
import com.example.demo.service.CTSPService;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;



import java.util.List;

@Service
@RequiredArgsConstructor
public class CTSPServiceImpl implements CTSPService {
    private final CTSPMapper ctspMapper;
    private final CTSPRepository ctspRepository;
    private final SanPhamRepository sanPhamRepository;
    private final MauSacRepository mauSacRepository;
    private final KichCoRepository kichCoRepository;


    @Override
    @Cacheable(value = "ctspAll")
    public List<CTSPResponse> getAllCTSP() {
        System.out.println("Querying DB..."); // Dùng để kiểm tra xem có cache hay không
        return ctspRepository.findAll()
                .stream()
                .map(ctspMapper::toDTO)
                .toList();
    }

    @Override
    public CTSPResponse getCTSPById(Integer id) {
        ChiTietSanPham chiTietSanPham = ctspRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Khong tim thay id"));
        return  ctspMapper.toDTO(chiTietSanPham);
    }

    @Override
    public List<CTSPResponse> getCTSPByName(String name) {
        return ctspRepository.findAllBySanPham_TenSP(name)
                .stream()
                .map(ctspMapper::toDTO)
                .toList();
    }

    @Override
    public CTSPResponse createCTSP(CTSPRequest ctspRequest) {
        SanPham sanPham = sanPhamRepository.findById(ctspRequest.getSanPham())
                .orElseThrow(() -> new RuntimeException("Khong tim thay san pham"));
        MauSac mauSac = mauSacRepository.findById(ctspRequest.getMauSac())
                .orElseThrow(() -> new RuntimeException("Khong tim thay mau sac"));
        KichCo kichCo = kichCoRepository.findById(ctspRequest.getKichCo())
                .orElseThrow(() -> new RuntimeException("Khong tim thay kich co"));

        ChiTietSanPham chiTietSanPham = ChiTietSanPham.builder()
                .soLuongTon(ctspRequest.getSoLuongTon())
                .giaBan(ctspRequest.getGiaBan())
                .sanPham(sanPham)
                .mauSac(mauSac)
                .kichCo(kichCo)
                .build();
        ChiTietSanPham  save = ctspRepository.save(chiTietSanPham);

        return ctspMapper.toDTO(save);
    }

    @Override
    public CTSPResponse updateCTSP(CTSPRequest ctspRequest, Integer id) {
        ChiTietSanPham chiTietSanPham = ctspRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Khong tim thay id"));
        SanPham sanPham = sanPhamRepository.findById(ctspRequest.getSanPham())
                .orElseThrow(() -> new RuntimeException("Khong tim thay san pham"));
        MauSac mauSac = mauSacRepository.findById(ctspRequest.getMauSac())
                .orElseThrow(() -> new RuntimeException("Khong tim thay mau sac"));
        KichCo kichCo = kichCoRepository.findById(ctspRequest.getKichCo())
                .orElseThrow(() -> new RuntimeException("Khong tim thay kich co"));

        chiTietSanPham.setSoLuongTon(ctspRequest.getSoLuongTon());
        chiTietSanPham.setGiaBan(ctspRequest.getGiaBan());
        chiTietSanPham.setSanPham(sanPham);
        chiTietSanPham.setMauSac(mauSac);
        chiTietSanPham.setKichCo(kichCo);
        ctspRepository.save(chiTietSanPham);
        return ctspMapper.toDTO(chiTietSanPham);
    }

    @Override
    public void deleteCTSPById(Integer id) {
        ctspRepository.deleteById(id);
    }
}
