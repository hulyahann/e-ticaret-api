package com.example.e_ticaret.controller;

import com.example.e_ticaret.entity.Kategori;
import com.example.e_ticaret.service.KategoriService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/kategoriler")
@RequiredArgsConstructor
public class KategoriController {

    private final KategoriService kategoriService;

    @GetMapping
    public List<Kategori> tumunuGetir() {
        return kategoriService.tumunuGetir();
    }

    @GetMapping("/{id}")
    public Kategori getir(@PathVariable Long id) {
        return kategoriService.getir(id);
    }

    @PostMapping
    public Kategori ekle(@RequestBody Kategori kategori) {
        return kategoriService.kaydet(kategori);
    }

    @DeleteMapping("/{id}")
    public void sil(@PathVariable Long id) {
        kategoriService.sil(id);
    }
}