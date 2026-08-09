package com.bilgiislem.hastaneotomasyon.service;

import com.bilgiislem.hastaneotomasyon.entity.CihazZimmet;
import com.bilgiislem.hastaneotomasyon.repository.CihazZimmetRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CihazZimmetService {

    @Autowired
    private CihazZimmetRepository cihazZimmetRepository;

    public List<CihazZimmet> tumZimmetleriGetir() {
        return cihazZimmetRepository.findAll();
    }

    public CihazZimmet zimmetEkle(CihazZimmet yeniZimmet) {
        // Yeni eklenen zimmet varsayılan olarak aktif başlasın
        yeniZimmet.setAktif(true);
        return cihazZimmetRepository.save(yeniZimmet);
    }
    
    public void zimmetSil(Long id) {
        cihazZimmetRepository.deleteById(id);
    }

    public CihazZimmet zimmetGuncelle(Long id, CihazZimmet guncelZimmet) {
        CihazZimmet mevcut = cihazZimmetRepository.findById(id).orElse(null);
        if (mevcut != null) {
            mevcut.setZimmet_tarihi(guncelZimmet.getZimmet_tarihi());
            mevcut.setIade_tarihi(guncelZimmet.getIade_tarihi());
            
            // İŞTE EKSİK OLAN VE İADE ALMAYI ENGELLEYEN SATIR BURASI:
            mevcut.setAktif(guncelZimmet.getAktif());
            mevcut.setAciklama(guncelZimmet.getAciklama());
            
            return cihazZimmetRepository.save(mevcut);
        }
        return null;
    }
}