package com.bilgiislem.hastaneotomasyon.controller;

import com.bilgiislem.hastaneotomasyon.entity.Personel;
import com.bilgiislem.hastaneotomasyon.service.PersonelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/personeller")
@CrossOrigin("*")
public class PersonelController {

    @Autowired
    private PersonelService personelService;

    @GetMapping
    public List<Personel> tumPersonelleriGetir() { 
        return personelService.tumPersonelleriGetir(); 
    }

    @PostMapping
    public Personel personelEkle(@RequestBody Personel yeniPersonel) { 
        return personelService.personelEkle(yeniPersonel); 
    }

    @DeleteMapping("/{id}")
    public void personelSil(@PathVariable Long id) { 
        personelService.personelSil(id); 
    }

    @PutMapping("/{id}")
    public Personel personelGuncelle(@PathVariable Long id, @RequestBody Personel guncelPersonel) {
        return personelService.personelGuncelle(id, guncelPersonel);
    }
}