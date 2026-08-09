package com.bilgiislem.hastaneotomasyon.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "CIHAZ_BAKIM")
public class CihazBakim {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long bakim_id;
    
    private LocalDate bakim_tarihi;
    
    // SQL: VARCHAR(50)
    @Column(length = 50)
    private String bakim_turu;
    
    // SQL: VARCHAR(1000)
    @Column(length = 1000)
    private String yapilan_islem;
    
    private LocalDate sonraki_bakim_tarihi;
    private Double maliyet;

    // --- İLİŞKİLER (FOREIGN KEYS) ---

    // SQL: cihaz_id INT NOT NULL
    @ManyToOne
    @JoinColumn(name = "cihaz_id", nullable = false)
    private Cihaz cihaz;

    // SQL: yapan_personel_id INT NOT NULL
    @ManyToOne
    @JoinColumn(name = "yapan_personel_id", nullable = false)
    private Personel yapanPersonel;

    // --- GETTER VE SETTER METOTLARI ---
    public Long getBakim_id() { return bakim_id; }
    public void setBakim_id(Long bakim_id) { this.bakim_id = bakim_id; }

    public LocalDate getBakim_tarihi() { return bakim_tarihi; }
    public void setBakim_tarihi(LocalDate bakim_tarihi) { this.bakim_tarihi = bakim_tarihi; }

    public String getBakim_turu() { return bakim_turu; }
    public void setBakim_turu(String bakim_turu) { this.bakim_turu = bakim_turu; }

    public String getYapilan_islem() { return yapilan_islem; }
    public void setYapilan_islem(String yapilan_islem) { this.yapilan_islem = yapilan_islem; }

    public LocalDate getSonraki_bakim_tarihi() { return sonraki_bakim_tarihi; }
    public void setSonraki_bakim_tarihi(LocalDate sonraki_bakim_tarihi) { this.sonraki_bakim_tarihi = sonraki_bakim_tarihi; }

    public Double getMaliyet() { return maliyet; }
    public void setMaliyet(Double maliyet) { this.maliyet = maliyet; }

    public Cihaz getCihaz() { return cihaz; }
    public void setCihaz(Cihaz cihaz) { this.cihaz = cihaz; }

    public Personel getYapanPersonel() { return yapanPersonel; }
    public void setYapanPersonel(Personel yapanPersonel) { this.yapanPersonel = yapanPersonel; }
}