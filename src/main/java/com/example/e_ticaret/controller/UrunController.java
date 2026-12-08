package com.example.e_ticaret.controller;

import com.example.e_ticaret.entity.Urun;
import com.example.e_ticaret.service.UrunService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/urunler")
@RequiredArgsConstructor
public class UrunController {

    private final UrunService urunService;

    @GetMapping
    public List<Urun> tumunuGetir() {
        return urunService.tumunuGetir();
    }

    @GetMapping("/{id}")
    public Urun getir(@PathVariable Long id) {
        return urunService.getir(id);
    }

    @PostMapping
    public Urun ekle(@RequestBody Urun urun, @RequestParam Long kategoriId) {
        return urunService.kaydet(urun, kategoriId);
    }

    @DeleteMapping("/{id}")
    public void sil(@PathVariable Long id) {
        urunService.sil(id);
    }
}