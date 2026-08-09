package com.bilgiislem.hastaneotomasyon.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Table(name = "ARIZA_ISLEM")
@Data // Getter ve Setter metotlarını otomatik oluşturur
public class ArizaIslem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long islem_id;
    
    private LocalDate islem_tarihi;
    
    // SQL: VARCHAR(30)
    @Column(length = 30)
    private String eski_durum;
    
    // SQL: VARCHAR(30)
    @Column(length = 30)
    private String yeni_durum;
    
    // SQL: VARCHAR(1000)
    @Column(length = 1000)
    private String yapilan_islem;
    
    // SQL: VARCHAR(500)
    @Column(length = 500)
    private String kullanilan_malzeme;

    // --- İLİŞKİLER (FOREIGN KEYS) ---

    // SQL: talep_id INT NOT NULL
    @ManyToOne
    @JoinColumn(name = "talep_id", nullable = false)
    private ArizaTalep talep;

    public Long getIslem_id() {
		return islem_id;
	}

	public void setIslem_id(Long islem_id) {
		this.islem_id = islem_id;
	}

	public LocalDate getIslem_tarihi() {
		return islem_tarihi;
	}

	public void setIslem_tarihi(LocalDate islem_tarihi) {
		this.islem_tarihi = islem_tarihi;
	}

	public String getEski_durum() {
		return eski_durum;
	}

	public void setEski_durum(String eski_durum) {
		this.eski_durum = eski_durum;
	}

	public String getYeni_durum() {
		return yeni_durum;
	}

	public void setYeni_durum(String yeni_durum) {
		this.yeni_durum = yeni_durum;
	}

	public String getYapilan_islem() {
		return yapilan_islem;
	}

	public void setYapilan_islem(String yapilan_islem) {
		this.yapilan_islem = yapilan_islem;
	}

	public String getKullanilan_malzeme() {
		return kullanilan_malzeme;
	}

	public void setKullanilan_malzeme(String kullanilan_malzeme) {
		this.kullanilan_malzeme = kullanilan_malzeme;
	}

	public ArizaTalep getTalep() {
		return talep;
	}

	public void setTalep(ArizaTalep talep) {
		this.talep = talep;
	}

	public Personel getPersonel() {
		return personel;
	}

	public void setPersonel(Personel personel) {
		this.personel = personel;
	}

	// SQL: personel_id INT NOT NULL (Eski kodda unutulan ilişki eklendi)
    @ManyToOne
    @JoinColumn(name = "personel_id", nullable = false)
    private Personel personel;
}