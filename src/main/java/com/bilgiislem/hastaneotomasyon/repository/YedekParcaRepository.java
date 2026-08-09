package com.bilgiislem.hastaneotomasyon.repository;

import com.bilgiislem.hastaneotomasyon.entity.YedekParca;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface YedekParcaRepository extends JpaRepository<YedekParca, Long> {
    // Spring Boot temel işlemleri otomatik halledecek.
}