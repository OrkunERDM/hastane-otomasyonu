package com.bilgiislem.hastaneotomasyon.service;

import com.bilgiislem.hastaneotomasyon.entity.Birim;
import com.bilgiislem.hastaneotomasyon.repository.BirimRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service // Spring'e bunun iş mantığı (beyin) katmanı olduğunu söylüyoruz
public class BirimService {

    @Autowired // Repository'yi (tesisatı) bu sınıfa otomatik bağlar
    private BirimRepository birimRepository;

    // 1. Veritabanındaki tüm birimleri listeleme işlevi
    public List<Birim> tumBirimleriGetir() {
        return birimRepository.findAll(); 
        // Bak, SQL yazmadık! findAll() metodu bizim için tüm veriyi çekti.
    }

    // 2. Veritabanına yeni birim ekleme işlevi
    public Birim birimEkle(Birim yeniBirim) {
        return birimRepository.save(yeniBirim);
        // save() metodu veriyi MySQL'e kaydetti.
    }
    
 // 3. Veritabanından birim silme işlevi
    public void birimSil(Long id) {
        birimRepository.deleteById(id);
    }

    // 4. Mevcut birimi güncelleme işlevi
    public Birim birimGuncelle(Long id, Birim guncelBirim) {
        // Önce veritabanında bu id'ye sahip bir birim var mı diye buluyoruz
        Birim mevcutBirim = birimRepository.findById(id).orElse(null);
        
        if (mevcutBirim != null) {
            // Eğer varsa, yeni gelen verileri eskisinin üzerine yazıyoruz
            mevcutBirim.setBirim_adi(guncelBirim.getBirim_adi());
            mevcutBirim.setKat_no(guncelBirim.getKat_no());
            mevcutBirim.setBina_adi(guncelBirim.getBina_adi());
            mevcutBirim.setAktif(guncelBirim.getAktif());
            
            // Güncellenmiş haliyle tekrar kaydediyoruz
            return birimRepository.save(mevcutBirim);
        }
        return null;
    }
    
    
    
}