package com.bilgiislem.hastaneotomasyon.controller;

import com.bilgiislem.hastaneotomasyon.entity.Siparis;
import com.bilgiislem.hastaneotomasyon.entity.YedekParca;
import com.bilgiislem.hastaneotomasyon.repository.SiparisRepository;
import com.bilgiislem.hastaneotomasyon.repository.YedekParcaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/siparisler")
@CrossOrigin(origins = "*")
public class SiparisController {

    @Autowired
    private SiparisRepository siparisRepository;

    @Autowired
    private YedekParcaRepository yedekParcaRepository;

    @GetMapping
    public List<Siparis> tumSiparisleriGetir() {
        return siparisRepository.findAll();
    }

    @PostMapping
    public Siparis yeniSiparisOlustur(@RequestBody Siparis siparis) {
        return siparisRepository.save(siparis);
    }

    // Akıllı Otomasyon: Sipariş durumu değiştiğinde çalışır
    @PutMapping("/{id}/durum")
    public Siparis siparisDurumuGuncelle(@PathVariable Long id, @RequestBody Siparis guncelVeri) {
        Optional<Siparis> mevcutSiparisOpt = siparisRepository.findById(id);
        
        if(mevcutSiparisOpt.isPresent()) {
            Siparis mevcutSiparis = mevcutSiparisOpt.get();
            String eskiDurum = mevcutSiparis.getSiparis_durumu();
            String yeniDurum = guncelVeri.getSiparis_durumu();

            // Eğer kargo yeni teslim edildiyse, deponun stok sayısını otomatik artır!
            if (yeniDurum.equals("TESLIM_ALINDI") && !eskiDurum.equals("TESLIM_ALINDI")) {
                YedekParca parca = mevcutSiparis.getYedekParca();
                if(parca != null) {
                    parca.setStok_miktari(parca.getStok_miktari() + mevcutSiparis.getSiparis_miktari());
                    yedekParcaRepository.save(parca); 
                }
            }
            
            mevcutSiparis.setSiparis_durumu(yeniDurum);
            return siparisRepository.save(mevcutSiparis);
        }
        return null;
    }
}