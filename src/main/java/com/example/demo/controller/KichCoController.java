package com.example.demo.controller;

import com.example.demo.entity.KichCo;
import com.example.demo.repository.KichCoRepository;
import com.example.demo.service.KichCoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/kich-co")
public class KichCoController {
    private final KichCoService kichCoService;

    @GetMapping
    public List<KichCo> findAll(){
        return kichCoService.findAll();
    }

    @PostMapping
    public KichCo save(@RequestBody KichCo kichCo){
        return kichCoService.create(kichCo);
    }

    @PutMapping("{id}")
    public KichCo update(@RequestBody KichCo kichCo,@PathVariable Integer id){
        return kichCoService.update(kichCo,id);
    }

    @DeleteMapping("{id}")
    public void deleteById(@RequestParam Integer id){
        kichCoService.deleteById(id);
    }
}
