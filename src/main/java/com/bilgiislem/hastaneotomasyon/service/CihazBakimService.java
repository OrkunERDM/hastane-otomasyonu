package com.bilgiislem.hastaneotomasyon.service;

import com.bilgiislem.hastaneotomasyon.entity.CihazBakim;
import com.bilgiislem.hastaneotomasyon.repository.CihazBakimRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CihazBakimService {

    @Autowired
    private CihazBakimRepository cihazBakimRepository;

    public List<CihazBakim> tumBakimlariGetir() {
        return cihazBakimRepository.findAll();
    }

    public CihazBakim bakimEkle(CihazBakim yeniBakim) {
        return cihazBakimRepository.save(yeniBakim);
    }
    
    public void bakimSil(Long id) {
        cihazBakimRepository.deleteById(id);
    }

    public CihazBakim bakimGuncelle(Long id, CihazBakim guncelBakim) {
        CihazBakim mevcut = cihazBakimRepository.findById(id).orElse(null);
        if (mevcut != null) {
            // Tarihi güncelliyoruz
            mevcut.setBakim_tarihi(guncelBakim.getBakim_tarihi());
            
            // "aciklama" yerine veritabanındaki "yapilan_islem"i güncelliyoruz
            mevcut.setYapilan_islem(guncelBakim.getYapilan_islem());
            
            // Bakım türünü de ekleyelim, daha eksiksiz olsun
            mevcut.setBakim_turu(guncelBakim.getBakim_turu());
            
            return cihazBakimRepository.save(mevcut);
        }
        return null;
    }
    
}