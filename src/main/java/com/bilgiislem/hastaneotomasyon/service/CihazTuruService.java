package com.bilgiislem.hastaneotomasyon.service;

import com.bilgiislem.hastaneotomasyon.entity.CihazTuru;
import com.bilgiislem.hastaneotomasyon.repository.CihazTuruRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CihazTuruService {

    @Autowired
    private CihazTuruRepository cihazTuruRepository;

    public List<CihazTuru> tumCihazTurleriniGetir() {
        return cihazTuruRepository.findAll();
    }

    public CihazTuru cihazTuruEkle(CihazTuru yeniCihazTuru) {
        return cihazTuruRepository.save(yeniCihazTuru);
    }
    
    public void cihazTuruSil(Long id) {
        cihazTuruRepository.deleteById(id);
    }

    public CihazTuru cihazTuruGuncelle(Long id, CihazTuru guncelCihazTuru) {
        CihazTuru mevcut = cihazTuruRepository.findById(id).orElse(null);
        if (mevcut != null) {
            mevcut.setCihaz_turu_adi(guncelCihazTuru.getCihaz_turu_adi());
            mevcut.setAciklama(guncelCihazTuru.getAciklama());
            return cihazTuruRepository.save(mevcut);
        }
        return null;
    }
}