package com.bilgiislem.hastaneotomasyon.controller;

import com.bilgiislem.hastaneotomasyon.entity.ArizaIslem;
import com.bilgiislem.hastaneotomasyon.service.ArizaIslemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ariza-islemleri")
public class ArizaIslemController {

    @Autowired
    private ArizaIslemService arizaIslemService;

    @GetMapping
    public List<ArizaIslem> tumIslemleriGetir() {
        return arizaIslemService.tumIslemleriGetir();
    }

    @PostMapping
    public ArizaIslem islemEkle(@RequestBody ArizaIslem yeniIslem) {
        return arizaIslemService.islemEkle(yeniIslem);
    }
    
    @DeleteMapping("/{id}")
    public void islemSil(@PathVariable Long id) {
        arizaIslemService.islemSil(id);
    }

    @PutMapping("/{id}")
    public ArizaIslem islemGuncelle(@PathVariable Long id, @RequestBody ArizaIslem guncelIslem) {
        return arizaIslemService.islemGuncelle(id, guncelIslem);
    }
    
}
