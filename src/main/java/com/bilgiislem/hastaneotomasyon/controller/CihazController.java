package com.bilgiislem.hastaneotomasyon.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bilgiislem.hastaneotomasyon.entity.Cihaz;
import com.bilgiislem.hastaneotomasyon.service.CihazService;

@RestController
@RequestMapping("/api/cihazlar")
@CrossOrigin("*")
public class CihazController {

    @Autowired
    private CihazService cihazService;

    // 1. Tüm Cihazları Getir
    @GetMapping
    public List<Cihaz> tumCihazlariGetir() {
        return cihazService.tumCihazlariGetir();
    }

    // 2. Yeni Cihaz Ekle
    @PostMapping
    public Cihaz cihazEkle(@RequestBody Cihaz yeniCihaz) {
        return cihazService.cihazEkle(yeniCihaz);
    }

    // 3. Cihaz Güncelle
    @PutMapping("/{id}")
    public Cihaz cihazGuncelle(@PathVariable Long id, @RequestBody Cihaz guncelCihaz) {
        return cihazService.cihazGuncelle(id, guncelCihaz);
    }
    
    // 4. Cihaz Silme İşlemi (İlişkisel Veritabanı Hata Kontrolü Eklenmiş Hali)
 // 4. Cihaz Silme İşlemi (Kurşun Geçirmez Hata Yakalama)
    @DeleteMapping("/{id}")
    public ResponseEntity<?> cihazSil(@PathVariable Long id) {
        try {
            cihazService.cihazSil(id); 
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            // Hata mesajlarının en derinine (Root Cause) kadar inip kelime araması yapıyoruz
            String hataMesaji = e.getMessage() != null ? e.getMessage().toLowerCase() : "";
            String kokHata = e.getCause() != null && e.getCause().getCause() != null ? e.getCause().getCause().getMessage().toLowerCase() : "";
            
            // Eğer hatanın herhangi bir yerinde "constraint" veya "foreign key" kelimesi geçiyorsa:
            if (hataMesaji.contains("constraint") || kokHata.contains("foreign key") || kokHata.contains("constraint")) {
                return ResponseEntity.badRequest().body("Bu cihaza ait geçmiş zimmet, arıza veya bakım kayıtları var! Cihazı sistemden tamamen silemezsiniz. Bunun yerine 'Güncelle' butonunu kullanarak cihaz durumunu 'HURDA' veya 'DEPODA' olarak değiştirebilirsiniz.");
            }
            
            // Farklı bir hata ise sebebini ekranda göster
            return ResponseEntity.internalServerError().body("Silme işlemi başarısız oldu. Hata Detayı: " + e.getMessage());
        }
    }
}