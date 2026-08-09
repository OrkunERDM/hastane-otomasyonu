package com.bilgiislem.hastaneotomasyon.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "CIHAZ_TURU")
@Data
public class CihazTuru {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long cihaz_turu_id;
    
    public Long getCihaz_turu_id() {
		return cihaz_turu_id;
	}
	public void setCihaz_turu_id(Long cihaz_turu_id) {
		this.cihaz_turu_id = cihaz_turu_id;
	}
	public String getCihaz_turu_adi() {
		return cihaz_turu_adi;
	}
	public void setCihaz_turu_adi(String cihaz_turu_adi) {
		this.cihaz_turu_adi = cihaz_turu_adi;
	}
	public String getAciklama() {
		return aciklama;
	}
	public void setAciklama(String aciklama) {
		this.aciklama = aciklama;
	}
	private String cihaz_turu_adi;
    private String aciklama;
}
