package com.bilgiislem.hastaneotomasyon.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Table(name = "ARIZA_TALEP")
@Data // Bu anotasyon getter/setter metotlarını otomatik oluşturur, kodu kalabalıktan kurtarır.
public class ArizaTalep {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long talep_id;
    
    // SQL: VARCHAR(30) UNIQUE
    @Column(unique = true, length = 30)
    private String talep_no;
    
    // SQL: VARCHAR(200)
    @Column(length = 200)
    private String baslik;
    
    // SQL: VARCHAR(1000)
    @Column(length = 1000)
    private String aciklama;
    
    // SQL: VARCHAR(20)
    @Column(length = 20)
    private String oncelik;
    
    private LocalDate talep_tarihi;
    
    // SQL: VARCHAR(30)
    @Column(length = 30)
    private String durum;
    
    private LocalDate atama_tarihi;
    
    private LocalDate cozum_tarihi;

    // --- İLİŞKİLER (FOREIGN KEYS) ---

    // SQL: talep_eden_personel_id INT NOT NULL
    @ManyToOne
    @JoinColumn(name = "talep_eden_personel_id", nullable = false)
    private Personel talepEdenPersonel;

    // SQL: cihaz_id INT NOT NULL
    @ManyToOne
    @JoinColumn(name = "cihaz_id", nullable = false)
    private Cihaz cihaz;

    // SQL: kategori_id INT
    @ManyToOne
    @JoinColumn(name = "kategori_id")
    private ArizaKategori kategori;

    public Long getTalep_id() {
		return talep_id;
	}

	public void setTalep_id(Long talep_id) {
		this.talep_id = talep_id;
	}

	public String getTalep_no() {
		return talep_no;
	}

	public void setTalep_no(String talep_no) {
		this.talep_no = talep_no;
	}

	public String getBaslik() {
		return baslik;
	}

	public void setBaslik(String baslik) {
		this.baslik = baslik;
	}

	public String getAciklama() {
		return aciklama;
	}

	public void setAciklama(String aciklama) {
		this.aciklama = aciklama;
	}

	public String getOncelik() {
		return oncelik;
	}

	public void setOncelik(String oncelik) {
		this.oncelik = oncelik;
	}

	public LocalDate getTalep_tarihi() {
		return talep_tarihi;
	}

	public void setTalep_tarihi(LocalDate talep_tarihi) {
		this.talep_tarihi = talep_tarihi;
	}

	public String getDurum() {
		return durum;
	}

	public void setDurum(String durum) {
		this.durum = durum;
	}

	public LocalDate getAtama_tarihi() {
		return atama_tarihi;
	}

	public void setAtama_tarihi(LocalDate atama_tarihi) {
		this.atama_tarihi = atama_tarihi;
	}

	public LocalDate getCozum_tarihi() {
		return cozum_tarihi;
	}

	public void setCozum_tarihi(LocalDate cozum_tarihi) {
		this.cozum_tarihi = cozum_tarihi;
	}

	public Personel getTalepEdenPersonel() {
		return talepEdenPersonel;
	}

	public void setTalepEdenPersonel(Personel talepEdenPersonel) {
		this.talepEdenPersonel = talepEdenPersonel;
	}

	public Cihaz getCihaz() {
		return cihaz;
	}

	public void setCihaz(Cihaz cihaz) {
		this.cihaz = cihaz;
	}

	public ArizaKategori getKategori() {
		return kategori;
	}

	public void setKategori(ArizaKategori kategori) {
		this.kategori = kategori;
	}

	public Personel getAtananPersonel() {
		return atananPersonel;
	}

	public void setAtananPersonel(Personel atananPersonel) {
		this.atananPersonel = atananPersonel;
	}

	// SQL: atanan_personel_id INT
    @ManyToOne
    @JoinColumn(name = "atanan_personel_id")
    private Personel atananPersonel;
}