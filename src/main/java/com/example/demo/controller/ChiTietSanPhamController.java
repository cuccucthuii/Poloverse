package com.example.demo.controller;

import com.example.demo.dto.ChiTietSanPham.CTSPRequest;
import com.example.demo.dto.ChiTietSanPham.CTSPResponse;
import com.example.demo.entity.ChiTietSanPham;
import com.example.demo.service.CTSPService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/ctsp")
public class ChiTietSanPhamController {
    private final CTSPService ctspService;

    @GetMapping
    public List<CTSPResponse> getAllCTSP(){
        return ctspService.getAllCTSP();
    }

    @PostMapping
    public ResponseEntity<CTSPResponse> saveCTSP(@RequestBody CTSPRequest ctspRequest){
        CTSPResponse ctsp = ctspService.createCTSP(ctspRequest);
        return ResponseEntity.ok(ctsp);
    }

    @PutMapping("{id}")
    public ResponseEntity<CTSPResponse> updateCTSP(@PathVariable Integer id, @RequestBody CTSPRequest ctspRequest){
        CTSPResponse ctsp = ctspService.updateCTSP(ctspRequest,id);
        return ResponseEntity.ok(ctsp);
    }

    @GetMapping("/id/{id}")
    public ResponseEntity<CTSPResponse> getCTSPById(@PathVariable Integer id){
        CTSPResponse ctsp = ctspService.getCTSPById(id);
        return ResponseEntity.ok(ctsp);
    }

    @GetMapping("/name/{name}")
    public List<CTSPResponse> getCTSPByName(@PathVariable String name){
        return ctspService.getCTSPByName(name);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Map<String, Object>> deleteCTSPById(@PathVariable Integer id){
        ctspService.deleteCTSPById(id);
        Map<String, Object> map = new HashMap<>();
        map.put("success", "Xoá thành công rồi nè");
        return ResponseEntity.ok(map);
    }

}
