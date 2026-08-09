package com.bilgiislem.hastaneotomasyon.service;

import com.bilgiislem.hastaneotomasyon.entity.Cihaz;
import com.bilgiislem.hastaneotomasyon.repository.CihazRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CihazService {

    @Autowired
    private CihazRepository cihazRepository;

    public List<Cihaz> tumCihazlariGetir() {
        return cihazRepository.findAll();
    }

    public Cihaz cihazEkle(Cihaz yeniCihaz) {
        return cihazRepository.save(yeniCihaz);
    }
    
    public void cihazSil(Long id) {
        cihazRepository.deleteById(id);
    }

    public Cihaz cihazGuncelle(Long id, Cihaz guncelCihaz) {
        // 1. Veritabanındaki mevcut cihazı bul
        Cihaz mevcutCihaz = cihazRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cihaz bulunamadı"));
        
        // 2. Yeni gelen verileri mevcut cihaza aktar
        mevcutCihaz.setDemirbas_no(guncelCihaz.getDemirbas_no());
        mevcutCihaz.setSeri_no(guncelCihaz.getSeri_no());
        mevcutCihaz.setModel(guncelCihaz.getModel());
        mevcutCihaz.setCihazTuru(guncelCihaz.getCihazTuru());
        mevcutCihaz.setMarka(guncelCihaz.getMarka());
        
        // 3. Durumu güncelle
        mevcutCihaz.setCihaz_durumu(guncelCihaz.getCihaz_durumu()); 
        
        // 4. Değişiklikleri veritabanına kaydet
        return cihazRepository.save(mevcutCihaz);
    }
}