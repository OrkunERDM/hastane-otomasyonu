package com.bilgiislem.hastaneotomasyon.service;

import com.bilgiislem.hastaneotomasyon.entity.ArizaTalep;
import com.bilgiislem.hastaneotomasyon.repository.ArizaTalepRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ArizaTalepService {

    @Autowired
    private ArizaTalepRepository arizaTalepRepository;

    public List<ArizaTalep> tumTalepleriGetir() {
        return arizaTalepRepository.findAll();
    }

    public ArizaTalep talepEkle(ArizaTalep yeniTalep) {
        return arizaTalepRepository.save(yeniTalep);
    }
    
    public void talepSil(Long id) {
        arizaTalepRepository.deleteById(id);
    }

    public ArizaTalep talepGuncelle(Long id, ArizaTalep guncelTalep) {
        ArizaTalep mevcut = arizaTalepRepository.findById(id).orElse(null);
        if (mevcut != null) {
            mevcut.setTalep_tarihi(guncelTalep.getTalep_tarihi());
            mevcut.setAciklama(guncelTalep.getAciklama());
            mevcut.setDurum(guncelTalep.getDurum());
            return arizaTalepRepository.save(mevcut);
        }
        return null;
    }
    
    
}