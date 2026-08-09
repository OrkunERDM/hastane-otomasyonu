package com.bilgiislem.hastaneotomasyon.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "PERSONEL")
public class Personel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long personel_id;

    // SQL: VARCHAR(20) NOT NULL UNIQUE
    @Column(length = 20, nullable = false, unique = true)
    private String sicil_no;
    
    // SQL: VARCHAR(50) NOT NULL
    @Column(length = 50, nullable = false)
    private String ad;
    
    // SQL: VARCHAR(50) NOT NULL
    @Column(length = 50, nullable = false)
    private String soyad;
    
    // SQL: VARCHAR(30)
    @Column(length = 30)
    private String personel_tipi;
    
    // SQL: VARCHAR(20)
    @Column(length = 20)
    private String telefon;
    
    // SQL: VARCHAR(100)
    @Column(length = 100)
    private String eposta;

    // --- SİSTEM GİRİŞ BİLGİLERİ ---
    private String kullanici_adi;
    private String sifre;
    private String rol = "KURUM_PERSONELI"; 

    @Column(nullable = false, columnDefinition = "boolean default true")
    private Boolean aktif = true;

    @ManyToOne
    @JoinColumn(name = "birim_id")
    private Birim birim;


    // ==========================================
    // MANUEL GETTER VE SETTER METODLARI
    // ==========================================

    public Long getPersonel_id() { return personel_id; }
    public void setPersonel_id(Long personel_id) { this.personel_id = personel_id; }

    public String getSicil_no() { return sicil_no; }
    public void setSicil_no(String sicil_no) { this.sicil_no = sicil_no; }

    public String getAd() { return ad; }
    public void setAd(String ad) { this.ad = ad; }

    public String getSoyad() { return soyad; }
    public void setSoyad(String soyad) { this.soyad = soyad; }

    public String getPersonel_tipi() { return personel_tipi; }
    public void setPersonel_tipi(String personel_tipi) { this.personel_tipi = personel_tipi; }

    public String getTelefon() { return telefon; }
    public void setTelefon(String telefon) { this.telefon = telefon; }

    public String getEposta() { return eposta; }
    public void setEposta(String eposta) { this.eposta = eposta; }

    public String getKullanici_adi() { return kullanici_adi; }
    public void setKullanici_adi(String kullanici_adi) { this.kullanici_adi = kullanici_adi; }
    
    public String getKullaniciAdi() { return kullanici_adi; }
    public void setKullaniciAdi(String kullaniciAdi) { this.kullanici_adi = kullaniciAdi; }

    public String getSifre() { return sifre; }
    public void setSifre(String sifre) { this.sifre = sifre; }

    public String getRol() { return rol; }
    public void setRol(String rol) { this.rol = rol; }

    public Boolean getAktif() { return aktif; }
    public void setAktif(Boolean aktif) { this.aktif = aktif; }

    public Birim getBirim() { return birim; }
    public void setBirim(Birim birim) { this.birim = birim; }

    // ==========================================
    // ESKİ SERVİSLERİN ÇÖKMEMESİ İÇİN KÖPRÜLER
    // ==========================================
    public String getUnvan() { return this.personel_tipi; }
    public void setUnvan(String unvan) { this.personel_tipi = unvan; }

    public String getEmail() { return this.eposta; }
    public void setEmail(String email) { this.eposta = email; }
}