package com.example.demo.service.impl;

import com.example.demo.entity.KichCo;
import com.example.demo.repository.KichCoRepository;
import com.example.demo.service.KichCoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class KichCoServiceImpl implements KichCoService {
    private final KichCoRepository kichCoRepository;


    @Override
    public List<KichCo> findAll() {
        return kichCoRepository.findAll();
    }

    @Override
    public KichCo create(KichCo kichCo) {
        return kichCoRepository.save(kichCo);
    }

    @Override
    public KichCo update(KichCo kichCo, Integer id) {
        KichCo sz = kichCoRepository.findById(id).orElseThrow(() -> new RuntimeException("Không tìm thấy id"));
        sz.setTenSize(kichCo.getTenSize());
        return sz;
    }

    @Override
    public KichCo findById(Integer id) {
        return kichCoRepository.findById(id).orElseThrow(() -> new RuntimeException("Khong tim thay id"));
    }

    @Override
    public void deleteById(Integer id) {
        kichCoRepository.deleteById(id);
    }
}
