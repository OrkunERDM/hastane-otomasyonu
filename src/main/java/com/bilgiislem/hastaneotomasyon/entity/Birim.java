package com.bilgiislem.hastaneotomasyon.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "BIRIM")
public class Birim {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long birim_id;

    // SQL: VARCHAR(100) NOT NULL
    @Column(length = 100, nullable = false)
    private String birim_adi;
    
    private Integer kat_no;
    
    // SQL: VARCHAR(100)
    @Column(length = 100)
    private String bina_adi;
    
    // SQL: TINYINT(1) DEFAULT 1
    @Column(nullable = false, columnDefinition = "boolean default true")
    private Boolean aktif = true;

    // --- GETTER VE SETTER METOTLARI ---

    public Long getBirim_id() {
        return birim_id;
    }

    public void setBirim_id(Long birim_id) {
        this.birim_id = birim_id;
    }

    public String getBirim_adi() {
        return birim_adi;
    }

    public void setBirim_adi(String birim_adi) {
        this.birim_adi = birim_adi;
    }

    public Integer getKat_no() {
        return kat_no;
    }

    public void setKat_no(Integer kat_no) {
        this.kat_no = kat_no;
    }

    public String getBina_adi() {
        return bina_adi;
    }

    public void setBina_adi(String bina_adi) {
        this.bina_adi = bina_adi;
    }

    public Boolean getAktif() {
        return aktif;
    }

    public void setAktif(Boolean aktif) {
        this.aktif = aktif;
    }
}