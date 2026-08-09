package com.bilgiislem.hastaneotomasyon.controller;

import com.bilgiislem.hastaneotomasyon.entity.CihazTuru;
import com.bilgiislem.hastaneotomasyon.service.CihazTuruService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cihaz-turleri")
@CrossOrigin("*")
public class CihazTuruController {

    @Autowired
    private CihazTuruService cihazTuruService;

    @GetMapping
    public List<CihazTuru> tumCihazTurleriniGetir() {
        return cihazTuruService.tumCihazTurleriniGetir();
    }

    @PostMapping
    public CihazTuru cihazTuruEkle(@RequestBody CihazTuru yeniCihazTuru) {
        return cihazTuruService.cihazTuruEkle(yeniCihazTuru);
    }
    
    @DeleteMapping("/{id}")
    public void cihazTuruSil(@PathVariable Long id) {
        cihazTuruService.cihazTuruSil(id);
    }

    @PutMapping("/{id}")
    public CihazTuru cihazTuruGuncelle(@PathVariable Long id, @RequestBody CihazTuru guncelCihazTuru) {
        return cihazTuruService.cihazTuruGuncelle(id, guncelCihazTuru);
    }
}