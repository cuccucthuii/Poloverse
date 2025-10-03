package com.example.demo.service;

import com.example.demo.entity.KichCo;

import java.util.List;

public interface KichCoService {
    List<KichCo> findAll();
    KichCo create(KichCo kichCo);
    KichCo update(KichCo kichCo, Integer id);
    KichCo findById(Integer id);
    void deleteById(Integer id);
}
