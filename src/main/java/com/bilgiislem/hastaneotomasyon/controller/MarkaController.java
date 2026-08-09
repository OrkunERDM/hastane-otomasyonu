package com.bilgiislem.hastaneotomasyon.controller;

import com.bilgiislem.hastaneotomasyon.entity.Marka;
import com.bilgiislem.hastaneotomasyon.service.MarkaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/markalar")
@CrossOrigin("*")
public class MarkaController {

    @Autowired
    private MarkaService markaService;

    @GetMapping
    public List<Marka> tumMarkalariGetir() {
        return markaService.tumMarkalariGetir();
    }

    @PostMapping
    public Marka markaEkle(@RequestBody Marka yeniMarka) {
        return markaService.markaEkle(yeniMarka);
    }
    
    @DeleteMapping("/{id}")
    public void markaSil(@PathVariable Long id) {
        markaService.markaSil(id);
    }

    @PutMapping("/{id}")
    public Marka markaGuncelle(@PathVariable Long id, @RequestBody Marka guncelMarka) {
        return markaService.markaGuncelle(id, guncelMarka);
    }
    
}