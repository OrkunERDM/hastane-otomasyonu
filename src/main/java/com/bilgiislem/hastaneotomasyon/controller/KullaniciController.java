package com.bilgiislem.hastaneotomasyon.controller;

import com.bilgiislem.hastaneotomasyon.entity.Kullanici;
import com.bilgiislem.hastaneotomasyon.repository.KullaniciRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/kullanici")
@CrossOrigin("*")
public class KullaniciController {

    @Autowired
    private KullaniciRepository kullaniciRepository;

    // Frontend'den gelen kullanıcı adı ve şifreyi kontrol eden Login metodu
    @PostMapping("/login")
    public Kullanici girisYap(@RequestBody Kullanici girisBilgileri) {
        Kullanici bulunanKullanici = kullaniciRepository.findByKullaniciAdiAndSifre(
                girisBilgileri.getKullaniciAdi(), 
                girisBilgileri.getSifre()
        );
        
        if (bulunanKullanici != null) {
            return bulunanKullanici; // Başarılıysa kullanıcıyı (rolüyle birlikte) HTML'e gönderir
        } else {
            throw new RuntimeException("Kullanıcı adı veya şifre hatalı!");
        }
    }
}