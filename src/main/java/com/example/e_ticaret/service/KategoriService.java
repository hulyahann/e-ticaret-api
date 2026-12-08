package com.example.e_ticaret.service;

import com.example.e_ticaret.entity.Kategori;
import com.example.e_ticaret.repository.KategoriRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class KategoriService {

    private final KategoriRepository kategoriRepository;

    public List<Kategori> tumunuGetir() {
        return kategoriRepository.findAll();
    }

    public Kategori getir(Long id) {
        return kategoriRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Kategori bulunamadı: " + id));
    }

    public Kategori kaydet(Kategori kategori) {
        return kategoriRepository.save(kategori);
    }

    public void sil(Long id) {
        kategoriRepository.deleteById(id);
    }
}