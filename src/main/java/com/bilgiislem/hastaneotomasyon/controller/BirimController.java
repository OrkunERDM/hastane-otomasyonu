package com.bilgiislem.hastaneotomasyon.controller;

import com.bilgiislem.hastaneotomasyon.entity.Birim;
import com.bilgiislem.hastaneotomasyon.service.BirimService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController // İnternetten gelen istekleri dinleyeceğini belirtir
@RequestMapping("/api/birimler") // Tarayıcıda yazacağımız adres (URL)
@CrossOrigin("*")
public class BirimController {

    @Autowired
    private BirimService birimService; // Beyin katmanımızı (Service) buraya bağlıyoruz

    // 1. GET İsteği: Tarayıcıdan bu adrese girildiğinde veritabanındaki tüm birimleri listeler
    @GetMapping
    public List<Birim> tumBirimleriGetir() {
        return birimService.tumBirimleriGetir();
    }

    // 2. POST İsteği: Dışarıdan (örneğin React'ten) yeni bir birim bilgisi gönderildiğinde bunu kaydeder
    @PostMapping
    public Birim birimEkle(@RequestBody Birim yeniBirim) {
        return birimService.birimEkle(yeniBirim);
    }
    
    
    
 // 3. DELETE İsteği: Tarayıcıdan bir id gönderildiğinde o birimi siler
    @DeleteMapping("/{id}")
    public void birimSil(@PathVariable Long id) {
        birimService.birimSil(id);
    }

    // 4. PUT İsteği: Dışarıdan güncel bilgiler geldiğinde mevcut birimi günceller
    @PutMapping("/{id}")
    public Birim birimGuncelle(@PathVariable Long id, @RequestBody Birim guncelBirim) {
        return birimService.birimGuncelle(id, guncelBirim);
    }
 
    
}
