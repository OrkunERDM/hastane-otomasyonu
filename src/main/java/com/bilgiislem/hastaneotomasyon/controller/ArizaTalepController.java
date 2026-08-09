package com.bilgiislem.hastaneotomasyon.controller;

import com.bilgiislem.hastaneotomasyon.entity.ArizaTalep;
import com.bilgiislem.hastaneotomasyon.service.ArizaTalepService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ariza-talepleri")
@CrossOrigin("*") // İŞTE EKSİK OLAN HAYATİ İZİN KODU BURASI!
public class ArizaTalepController {

    @Autowired
    private ArizaTalepService arizaTalepService;

    @GetMapping
    public List<ArizaTalep> tumTalepleriGetir() {
        return arizaTalepService.tumTalepleriGetir();
    }

    @PostMapping
    public ArizaTalep talepEkle(@RequestBody ArizaTalep yeniTalep) {
        return arizaTalepService.talepEkle(yeniTalep);
    }
    
    @DeleteMapping("/{id}")
    public void talepSil(@PathVariable Long id) {
        arizaTalepService.talepSil(id);
    }

    @PutMapping("/{id}")
    public ArizaTalep talepGuncelle(@PathVariable Long id, @RequestBody ArizaTalep guncelTalep) {
        return arizaTalepService.talepGuncelle(id, guncelTalep);
    }
}