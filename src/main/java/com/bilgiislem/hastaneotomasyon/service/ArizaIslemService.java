package com.bilgiislem.hastaneotomasyon.service;

import com.bilgiislem.hastaneotomasyon.entity.ArizaIslem;
import com.bilgiislem.hastaneotomasyon.repository.ArizaIslemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ArizaIslemService {

    @Autowired
    private ArizaIslemRepository arizaIslemRepository;

    public List<ArizaIslem> tumIslemleriGetir() {
        return arizaIslemRepository.findAll();
    }

    public ArizaIslem islemEkle(ArizaIslem yeniIslem) {
        return arizaIslemRepository.save(yeniIslem);
    }
    
    public void islemSil(Long id) {
        arizaIslemRepository.deleteById(id);
    }

    public ArizaIslem islemGuncelle(Long id, ArizaIslem guncelIslem) {
        ArizaIslem mevcut = arizaIslemRepository.findById(id).orElse(null);
        if (mevcut != null) {
            mevcut.setIslem_tarihi(guncelIslem.getIslem_tarihi());
            mevcut.setYapilan_islem(guncelIslem.getYapilan_islem());
            return arizaIslemRepository.save(mevcut);
        }
        return null;
    }
    
}