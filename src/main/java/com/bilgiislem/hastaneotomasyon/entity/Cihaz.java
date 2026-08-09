package com.bilgiislem.hastaneotomasyon.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Table(name = "CIHAZ")
@Data // Getter ve Setter metotlarını otomatik oluşturur
public class Cihaz {

    public Long getCihaz_id() {
		return cihaz_id;
	}

	public void setCihaz_id(Long cihaz_id) {
		this.cihaz_id = cihaz_id;
	}

	public String getDemirbas_no() {
		return demirbas_no;
	}

	public void setDemirbas_no(String demirbas_no) {
		this.demirbas_no = demirbas_no;
	}

	public String getSeri_no() {
		return seri_no;
	}

	public void setSeri_no(String seri_no) {
		this.seri_no = seri_no;
	}

	public String getModel() {
		return model;
	}

	public void setModel(String model) {
		this.model = model;
	}

	public String getIp_adresi() {
		return ip_adresi;
	}

	public void setIp_adresi(String ip_adresi) {
		this.ip_adresi = ip_adresi;
	}

	public String getMac_adresi() {
		return mac_adresi;
	}

	public void setMac_adresi(String mac_adresi) {
		this.mac_adresi = mac_adresi;
	}

	public LocalDate getAlim_tarihi() {
		return alim_tarihi;
	}

	public void setAlim_tarihi(LocalDate alim_tarihi) {
		this.alim_tarihi = alim_tarihi;
	}

	public LocalDate getGaranti_bitis_tarihi() {
		return garanti_bitis_tarihi;
	}

	public void setGaranti_bitis_tarihi(LocalDate garanti_bitis_tarihi) {
		this.garanti_bitis_tarihi = garanti_bitis_tarihi;
	}

	public String getCihaz_durumu() {
		return cihaz_durumu;
	}

	public void setCihaz_durumu(String cihaz_durumu) {
		this.cihaz_durumu = cihaz_durumu;
	}

	public String getAciklama() {
		return aciklama;
	}

	public void setAciklama(String aciklama) {
		this.aciklama = aciklama;
	}

	public CihazTuru getCihazTuru() {
		return cihazTuru;
	}

	public void setCihazTuru(CihazTuru cihazTuru) {
		this.cihazTuru = cihazTuru;
	}

	public Marka getMarka() {
		return marka;
	}

	public void setMarka(Marka marka) {
		this.marka = marka;
	}

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long cihaz_id;
    
    // SQL: VARCHAR(30) NOT NULL UNIQUE
    @Column(length = 30, nullable = false, unique = true)
    private String demirbas_no;
    
    // SQL: VARCHAR(100) UNIQUE
    @Column(length = 100, unique = true)
    private String seri_no;
    
    // SQL: VARCHAR(100)
    @Column(length = 100)
    private String model;
    
    // SQL: VARCHAR(20)
    @Column(length = 20)
    private String ip_adresi;
    
    // SQL: VARCHAR(30)
    @Column(length = 30)
    private String mac_adresi;
    
    private LocalDate alim_tarihi;
    
    private LocalDate garanti_bitis_tarihi;
    
    // SQL: VARCHAR(30)
    @Column(length = 30)
    private String cihaz_durumu;
    
    // SQL: VARCHAR(500)
    @Column(length = 500)
    private String aciklama;

    // --- İLİŞKİLER (FOREIGN KEYS) ---

    // SQL: cihaz_turu_id INT NOT NULL
    @ManyToOne
    @JoinColumn(name = "cihaz_turu_id", nullable = false)
    private CihazTuru cihazTuru;

    // SQL: marka_id INT NOT NULL
    @ManyToOne
    @JoinColumn(name = "marka_id", nullable = false)
    private Marka marka;
}