package com.bilgiislem.hastaneotomasyon.controller;

import com.bilgiislem.hastaneotomasyon.entity.YedekParca;
import com.bilgiislem.hastaneotomasyon.repository.YedekParcaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/yedek-parcalar")
@CrossOrigin(origins = "*") 
public class YedekParcaController {

    @Autowired
    private YedekParcaRepository yedekParcaRepository;

    @GetMapping
    public List<YedekParca> tumParcalariGetir() {
        return yedekParcaRepository.findAll();
    }

    @PostMapping
    public YedekParca yeniParcaEkle(@RequestBody YedekParca yedekParca) {
        return yedekParcaRepository.save(yedekParca);
    }
}