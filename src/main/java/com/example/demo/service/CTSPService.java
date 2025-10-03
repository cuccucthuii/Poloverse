package com.example.demo.service;

import com.example.demo.dto.ChiTietSanPham.CTSPRequest;
import com.example.demo.dto.ChiTietSanPham.CTSPResponse;

import java.util.List;

public interface CTSPService {
    List<CTSPResponse> getAllCTSP();
    CTSPResponse getCTSPById(Integer id);
    List<CTSPResponse> getCTSPByName(String name);
    CTSPResponse createCTSP(CTSPRequest ctspRequest);
    CTSPResponse updateCTSP(CTSPRequest ctspRequest, Integer id);
    void deleteCTSPById(Integer id);
}
