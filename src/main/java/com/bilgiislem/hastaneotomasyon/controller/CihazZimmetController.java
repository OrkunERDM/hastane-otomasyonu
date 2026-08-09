package com.bilgiislem.hastaneotomasyon.controller;

import com.bilgiislem.hastaneotomasyon.entity.CihazZimmet;
import com.bilgiislem.hastaneotomasyon.service.CihazZimmetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/zimmetler")
@CrossOrigin("*")
public class CihazZimmetController {

    @Autowired
    private CihazZimmetService cihazZimmetService;

    @GetMapping
    public List<CihazZimmet> tumZimmetleriGetir() {
        return cihazZimmetService.tumZimmetleriGetir();
    }

    @PostMapping
    public CihazZimmet zimmetEkle(@RequestBody CihazZimmet yeniZimmet) {
        return cihazZimmetService.zimmetEkle(yeniZimmet);
    }
    
    @DeleteMapping("/{id}")
    public void zimmetSil(@PathVariable Long id) {
        cihazZimmetService.zimmetSil(id);
    }

    @PutMapping("/{id}")
    public CihazZimmet zimmetGuncelle(@PathVariable Long id, @RequestBody CihazZimmet guncelZimmet) {
        return cihazZimmetService.zimmetGuncelle(id, guncelZimmet);
    }
    
}