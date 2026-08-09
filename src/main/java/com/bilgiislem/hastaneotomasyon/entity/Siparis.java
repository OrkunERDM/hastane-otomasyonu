package com.bilgiislem.hastaneotomasyon.entity;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonProperty;

@Entity
@Table(name = "SIPARIS")
public class Siparis {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @JsonProperty("siparis_id")
    private Long siparis_id;

    // Hangi yedek parça sipariş edildi? (Bağlantı)
    @ManyToOne
    @JoinColumn(name = "parca_id")
    private YedekParca yedekParca;

    @JsonProperty("siparis_miktari")
    private Integer siparis_miktari;

    // BEKLEMEDE, KARGODA, TESLIM_ALINDI, IPTAL
    @JsonProperty("siparis_durumu")
    private String siparis_durumu = "BEKLEMEDE"; 

    @JsonProperty("siparis_tarihi")
    private String siparis_tarihi;

    // ==========================================
    // GETTER VE SETTER METODLARI
    // ==========================================
    public Long getSiparis_id() { return siparis_id; }
    public void setSiparis_id(Long siparis_id) { this.siparis_id = siparis_id; }

    public YedekParca getYedekParca() { return yedekParca; }
    public void setYedekParca(YedekParca yedekParca) { this.yedekParca = yedekParca; }

    public Integer getSiparis_miktari() { return siparis_miktari; }
    public void setSiparis_miktari(Integer siparis_miktari) { this.siparis_miktari = siparis_miktari; }

    public String getSiparis_durumu() { return siparis_durumu; }
    public void setSiparis_durumu(String siparis_durumu) { this.siparis_durumu = siparis_durumu; }

    public String getSiparis_tarihi() { return siparis_tarihi; }
    public void setSiparis_tarihi(String siparis_tarihi) { this.siparis_tarihi = siparis_tarihi; }
}
