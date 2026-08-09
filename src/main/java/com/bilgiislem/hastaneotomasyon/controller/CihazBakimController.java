package com.bilgiislem.hastaneotomasyon.controller;

import com.bilgiislem.hastaneotomasyon.entity.CihazBakim;
import com.bilgiislem.hastaneotomasyon.service.CihazBakimService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cihaz-bakimlari")
@CrossOrigin("*")
public class CihazBakimController {

    @Autowired
    private CihazBakimService cihazBakimService;

    @GetMapping
    public List<CihazBakim> tumBakimlariGetir() {
        return cihazBakimService.tumBakimlariGetir();
    }

    @PostMapping
    public CihazBakim bakimEkle(@RequestBody CihazBakim yeniBakim) {
        return cihazBakimService.bakimEkle(yeniBakim);
    }
    
    @DeleteMapping("/{id}")
    public void bakimSil(@PathVariable Long id) {
        cihazBakimService.bakimSil(id);
    }

    @PutMapping("/{id}")
    public CihazBakim bakimGuncelle(@PathVariable Long id, @RequestBody CihazBakim guncelBakim) {
        return cihazBakimService.bakimGuncelle(id, guncelBakim);
    }
    
}