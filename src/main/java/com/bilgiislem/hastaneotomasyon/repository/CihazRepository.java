package com.bilgiislem.hastaneotomasyon.repository;

import com.bilgiislem.hastaneotomasyon.entity.Cihaz;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CihazRepository extends JpaRepository<Cihaz, Long> {
}