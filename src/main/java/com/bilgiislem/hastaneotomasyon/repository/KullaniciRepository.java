package com.bilgiislem.hastaneotomasyon.repository;

import com.bilgiislem.hastaneotomasyon.entity.Kullanici;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface KullaniciRepository extends JpaRepository<Kullanici, Long> {
    
    // Kullanıcı adı ve şifreye göre veritabanında arama yapan özel metod
    Kullanici findByKullaniciAdiAndSifre(String kullaniciAdi, String sifre);
}