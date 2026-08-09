package com.bilgiislem.hastaneotomasyon.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "ARIZA_KATEGORI")
public class ArizaKategori {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long kategori_id;
    
    @Column(length = 100, nullable = false)
    private String kategori_adi;
    
    @Column(length = 250)
    private String aciklama;

    // --- GETTER VE SETTER METOTLARI ---
    public Long getKategori_id() { return kategori_id; }
    public void setKategori_id(Long kategori_id) { this.kategori_id = kategori_id; }
    
    public String getKategori_adi() { return kategori_adi; }
    public void setKategori_adi(String kategori_adi) { this.kategori_adi = kategori_adi; }
    
    public String getAciklama() { return aciklama; }
    public void setAciklama(String aciklama) { this.aciklama = aciklama; }
}