package com.bilgiislem.hastaneotomasyon.repository;

import com.bilgiislem.hastaneotomasyon.entity.ArizaIslem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ArizaIslemRepository extends JpaRepository<ArizaIslem, Long> {
}