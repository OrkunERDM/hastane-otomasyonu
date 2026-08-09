package com.bilgiislem.hastaneotomasyon.service;

import com.bilgiislem.hastaneotomasyon.entity.Marka;
import com.bilgiislem.hastaneotomasyon.repository.MarkaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MarkaService {

    @Autowired
    private MarkaRepository markaRepository;

    public List<Marka> tumMarkalariGetir() {
        return markaRepository.findAll();
    }

    public Marka markaEkle(Marka yeniMarka) {
        return markaRepository.save(yeniMarka);
    }
    
    public void markaSil(Long id) {
        markaRepository.deleteById(id);
    }

    public Marka markaGuncelle(Long id, Marka guncelMarka) {
        Marka mevcut = markaRepository.findById(id).orElse(null);
        if (mevcut != null) {
            mevcut.setMarka_adi(guncelMarka.getMarka_adi());
            return markaRepository.save(mevcut);
        }
        return null;
    }
}