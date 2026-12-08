package com.example.e_ticaret.service;

import com.example.e_ticaret.entity.Kategori;
import com.example.e_ticaret.entity.Urun;
import com.example.e_ticaret.repository.UrunRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UrunService {

    private final UrunRepository urunRepository;
    private final KategoriService kategoriService;

    public List<Urun> tumunuGetir() {
        return urunRepository.findAll();
    }

    public Urun getir(Long id) {
        return urunRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ürün bulunamadı: " + id));
    }

    public Urun kaydet(Urun urun, Long kategoriId) {
        Kategori kategori = kategoriService.getir(kategoriId);
        urun.setKategori(kategori);
        return urunRepository.save(urun);
    }

    public void sil(Long id) {
        urunRepository.deleteById(id);
    }
}