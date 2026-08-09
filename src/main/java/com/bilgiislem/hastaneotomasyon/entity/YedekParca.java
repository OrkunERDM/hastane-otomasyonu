package com.bilgiislem.hastaneotomasyon.entity;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonProperty;

@Entity
@Table(name = "YEDEK_PARCA")
public class YedekParca {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @JsonProperty("parca_id")
    private Long parca_id;

    @JsonProperty("parca_adi")
    private String parca_adi;

    @JsonProperty("stok_miktari")
    private Integer stok_miktari;

    @JsonProperty("kutu_numarasi")
    private String kutu_numarasi;

    @JsonProperty("kritik_stok_seviyesi")
    private Integer kritik_stok_seviyesi;

    // ==========================================
    // GETTER VE SETTER METODLARI
    // ==========================================
    public Long getParca_id() { return parca_id; }
    public void setParca_id(Long parca_id) { this.parca_id = parca_id; }

    public String getParca_adi() { return parca_adi; }
    public void setParca_adi(String parca_adi) { this.parca_adi = parca_adi; }

    public Integer getStok_miktari() { return stok_miktari; }
    public void setStok_miktari(Integer stok_miktari) { this.stok_miktari = stok_miktari; }

    public String getKutu_numarasi() { return kutu_numarasi; }
    public void setKutu_numarasi(String kutu_numarasi) { this.kutu_numarasi = kutu_numarasi; }

    public Integer getKritik_stok_seviyesi() { return kritik_stok_seviyesi; }
    public void setKritik_stok_seviyesi(Integer kritik_stok_seviyesi) { this.kritik_stok_seviyesi = kritik_stok_seviyesi; }
}