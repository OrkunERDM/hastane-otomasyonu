package com.bilgiislem.hastaneotomasyon.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "MARKA")
public class Marka {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long marka_id;
    
    // SQL: VARCHAR(50) NOT NULL
    @Column(length = 50, nullable = false)
    private String marka_adi;

    // --- GETTER VE SETTER METOTLARI ---
    public Long getMarka_id() { return marka_id; }
    public void setMarka_id(Long marka_id) { this.marka_id = marka_id; }

    public String getMarka_adi() { return marka_adi; }
    public void setMarka_adi(String marka_adi) { this.marka_adi = marka_adi; }
}