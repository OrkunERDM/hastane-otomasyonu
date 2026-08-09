package com.bilgiislem.hastaneotomasyon.repository;

import com.bilgiislem.hastaneotomasyon.entity.Birim;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository // Spring'e bunun bir veritabanı deposu olduğunu söylüyoruz
public interface BirimRepository extends JpaRepository<Birim, Long> {
    
    // İçerisi şu an tamamen boş! Çünkü JpaRepository bizim için 
    // ekleme, silme, listeleme gibi tüm temel metotları arka planda otomatik hazırlıyor.
    
}