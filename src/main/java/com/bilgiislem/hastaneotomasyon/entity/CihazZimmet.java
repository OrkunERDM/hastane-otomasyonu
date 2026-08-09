package com.bilgiislem.hastaneotomasyon.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "CIHAZ_ZIMMET")
public class CihazZimmet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long zimmet_id;
    
    private LocalDate zimmet_tarihi;
    private LocalDate iade_tarihi;
    private Boolean aktif;
    
    // SQL: VARCHAR(500)
    @Column(length = 500)
    private String aciklama;

    // --- İLİŞKİLER (FOREIGN KEYS) ---

    // SQL: cihaz_id INT NOT NULL
    @ManyToOne
    @JoinColumn(name = "cihaz_id", nullable = false)
    private Cihaz cihaz;

    // SQL: birim_id INT
    @ManyToOne
    @JoinColumn(name = "birim_id")
    private Birim birim;

    // SQL: personel_id INT
    @ManyToOne
    @JoinColumn(name = "personel_id")
    private Personel personel;

    // --- GETTER VE SETTER METOTLARI ---
    public Long getZimmet_id() { return zimmet_id; }
    public void setZimmet_id(Long zimmet_id) { this.zimmet_id = zimmet_id; }

    public LocalDate getZimmet_tarihi() { return zimmet_tarihi; }
    public void setZimmet_tarihi(LocalDate zimmet_tarihi) { this.zimmet_tarihi = zimmet_tarihi; }

    public LocalDate getIade_tarihi() { return iade_tarihi; }
    public void setIade_tarihi(LocalDate iade_tarihi) { this.iade_tarihi = iade_tarihi; }

    public Boolean getAktif() { return aktif; }
    public void setAktif(Boolean aktif) { this.aktif = aktif; }

    public String getAciklama() { return aciklama; }
    public void setAciklama(String aciklama) { this.aciklama = aciklama; }

    public Cihaz getCihaz() { return cihaz; }
    public void setCihaz(Cihaz cihaz) { this.cihaz = cihaz; }

    public Birim getBirim() { return birim; }
    public void setBirim(Birim birim) { this.birim = birim; }

    public Personel getPersonel() { return personel; }
    public void setPersonel(Personel personel) { this.personel = personel; }
}