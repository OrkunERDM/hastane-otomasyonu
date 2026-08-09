package com.bilgiislem.hastaneotomasyon.service;

import com.bilgiislem.hastaneotomasyon.entity.ArizaKategori;
import com.bilgiislem.hastaneotomasyon.repository.ArizaKategoriRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ArizaKategoriService {

    @Autowired
    private ArizaKategoriRepository arizaKategoriRepository;

    public List<ArizaKategori> tumKategorileriGetir() {
        return arizaKategoriRepository.findAll();
    }

    public ArizaKategori kategoriEkle(ArizaKategori yeniKategori) {
        return arizaKategoriRepository.save(yeniKategori);
    }
    
    public void kategoriSil(Long id) {
        arizaKategoriRepository.deleteById(id);
    }

    public ArizaKategori kategoriGuncelle(Long id, ArizaKategori guncelKategori) {
        ArizaKategori mevcut = arizaKategoriRepository.findById(id).orElse(null);
        if (mevcut != null) {
            mevcut.setKategori_adi(guncelKategori.getKategori_adi());
            mevcut.setAciklama(guncelKategori.getAciklama());
            return arizaKategoriRepository.save(mevcut);
        }
        return null;
    }
    
}