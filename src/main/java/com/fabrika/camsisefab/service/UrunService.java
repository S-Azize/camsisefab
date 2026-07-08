package com.fabrika.camsisefab.service;

import com.fabrika.camsisefab.entity.Urun;
import com.fabrika.camsisefab.repository.UrunRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UrunService {
    @Autowired
    private UrunRepository urunRepository;

    public List<Urun> tumUrunler() {
        return urunRepository.findAll();
    }

    public void kaydet(Urun urun) {
        urunRepository.save(urun);
    }

    public Urun idIleBul(Long id) {
        return urunRepository.findById(id).orElseThrow();
    }

    public void sil(Long id) {
        urunRepository.deleteById(id);
    }
}
