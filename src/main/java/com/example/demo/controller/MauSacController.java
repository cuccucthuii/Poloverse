package com.example.demo.controller;

import com.example.demo.entity.MauSac;
import com.example.demo.service.MauSacService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/mau-sac")
public class MauSacController {
    private final MauSacService mauSacService;

    @GetMapping
    public List<MauSac> getAllMauSac() {
        return mauSacService.getAllMauSac();
    }

    @PostMapping
    public MauSac createMauSac(MauSac mauSac) {
        return mauSacService.createMauSac(mauSac);
    }

    @PutMapping("{id}")
    public MauSac updateMauSac(@RequestBody MauSac mauSac, @PathVariable Integer maMau) {
        return mauSacService.updateMauSac(mauSac, maMau);
    }

    @DeleteMapping("{id}")
    public void deleteMauSac(@PathVariable Integer maMau) {
        mauSacService.deleteMauSac(maMau);
    }
}
