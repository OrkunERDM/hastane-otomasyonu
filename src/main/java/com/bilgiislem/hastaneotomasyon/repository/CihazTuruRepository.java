package com.bilgiislem.hastaneotomasyon.repository;

import com.bilgiislem.hastaneotomasyon.entity.CihazTuru;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CihazTuruRepository extends JpaRepository<CihazTuru, Long> {
}