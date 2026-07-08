package com.fabrika.camsisefab.service;

import com.fabrika.camsisefab.entity.HammaddeStok;
import com.fabrika.camsisefab.repository.HammaddeStokRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HammaddeStokService {
    @Autowired
    private HammaddeStokRepository hammaddeStokRepository;

    public List<HammaddeStok> tumStoklar() {
        return hammaddeStokRepository.findAll();
    }

    public void kaydet(HammaddeStok hammaddeStok) {
        hammaddeStokRepository.save(hammaddeStok);
    }

    public HammaddeStok idIleBul(Long id) {
        return hammaddeStokRepository.findById(id).orElseThrow();
    }

    public void sil(Long id) {
        hammaddeStokRepository.deleteById(id);
    }
}

