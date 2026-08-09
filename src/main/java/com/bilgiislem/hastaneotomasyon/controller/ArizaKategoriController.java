package com.bilgiislem.hastaneotomasyon.controller;

import com.bilgiislem.hastaneotomasyon.entity.ArizaKategori;
import com.bilgiislem.hastaneotomasyon.service.ArizaKategoriService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ariza-kategorileri")
public class ArizaKategoriController {

    @Autowired
    private ArizaKategoriService arizaKategoriService;

    @GetMapping
    public List<ArizaKategori> tumKategorileriGetir() {
        return arizaKategoriService.tumKategorileriGetir();
    }

    @PostMapping
    public ArizaKategori kategoriEkle(@RequestBody ArizaKategori yeniKategori) {
        return arizaKategoriService.kategoriEkle(yeniKategori);
    }
    
    @DeleteMapping("/{id}")
    public void kategoriSil(@PathVariable Long id) {
        arizaKategoriService.kategoriSil(id);
    }

    @PutMapping("/{id}")
    public ArizaKategori kategoriGuncelle(@PathVariable Long id, @RequestBody ArizaKategori guncelKategori) {
        return arizaKategoriService.kategoriGuncelle(id, guncelKategori);
    }
    
}