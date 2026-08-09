package com.bilgiislem.hastaneotomasyon.service;

import com.bilgiislem.hastaneotomasyon.entity.Personel;
import com.bilgiislem.hastaneotomasyon.repository.PersonelRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PersonelService {

    @Autowired
    private PersonelRepository personelRepository;

    public List<Personel> tumPersonelleriGetir() {
        return personelRepository.findAll();
    }

    public Personel personelEkle(Personel yeniPersonel) {
        return personelRepository.save(yeniPersonel);
    }
    
    public void personelSil(Long id) {
        personelRepository.deleteById(id);
    }

    public Personel personelGuncelle(Long id, Personel guncelPersonel) {
        Personel mevcutPersonel = personelRepository.findById(id).orElse(null);
        
        if (mevcutPersonel != null) {
            // Temel ve İletişim Bilgileri
            mevcutPersonel.setSicil_no(guncelPersonel.getSicil_no());
            mevcutPersonel.setAd(guncelPersonel.getAd());
            mevcutPersonel.setSoyad(guncelPersonel.getSoyad());
            mevcutPersonel.setTelefon(guncelPersonel.getTelefon());
            mevcutPersonel.setEposta(guncelPersonel.getEposta());
            mevcutPersonel.setPersonel_tipi(guncelPersonel.getPersonel_tipi());
            
            // Sistem Giriş ve Yetki Bilgileri
            mevcutPersonel.setKullanici_adi(guncelPersonel.getKullanici_adi());
            mevcutPersonel.setSifre(guncelPersonel.getSifre());
            mevcutPersonel.setRol(guncelPersonel.getRol());
            mevcutPersonel.setAktif(guncelPersonel.getAktif());
            
            // İlişkili Tablo (Birim) Güncellemesi
            if (guncelPersonel.getBirim() != null) {
                mevcutPersonel.setBirim(guncelPersonel.getBirim());
            }
            
            return personelRepository.save(mevcutPersonel);
        }
        return null;
    }
}