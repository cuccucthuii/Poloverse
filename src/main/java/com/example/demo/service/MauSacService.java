package com.example.demo.service;

import com.example.demo.entity.MauSac;

import java.util.List;

public interface MauSacService {
    List<MauSac> getAllMauSac();
    MauSac createMauSac(MauSac mauSac);
    MauSac updateMauSac(MauSac mauSac, Integer maMau);
    void deleteMauSac(Integer maMau);
}
