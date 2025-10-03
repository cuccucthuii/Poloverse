package com.example.demo.service.impl;

import com.example.demo.entity.MauSac;
import com.example.demo.repository.MauSacRepository;
import com.example.demo.service.MauSacService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MauSacServiceImpl implements MauSacService {
    private final MauSacRepository mauSacRepository;

    @Override
    public List<MauSac> getAllMauSac() {
        return mauSacRepository.findAll();
    }

    @Override
    public MauSac createMauSac(MauSac mauSac) {
        return mauSacRepository.save(mauSac);
    }

    @Override
    public MauSac updateMauSac(MauSac mauSac, Integer maMau) {
        MauSac ms = mauSacRepository.findById(maMau).orElseThrow(() -> new RuntimeException("Không tìm thấy ID"));
        ms.setTenMau(mauSac.getTenMau());
        return mauSacRepository.save(ms);
    }

    @Override
    public void deleteMauSac(Integer maMau) {
        mauSacRepository.deleteById(maMau);
    }

}
