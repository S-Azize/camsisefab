package com.fabrika.camsisefab.service;

import com.fabrika.camsisefab.entity.UretimEmri;
import com.fabrika.camsisefab.repository.UretimEmriRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UretimEmriService {
    @Autowired
    private UretimEmriRepository uretimEmriRepository;

    public List<UretimEmri> tumEmirleri() {
        return uretimEmriRepository.findAll();
    }

    public void kaydet(UretimEmri uretimEmri) {
        uretimEmriRepository.save(uretimEmri);
    }

    public UretimEmri idIleBul(Long id) {
        return uretimEmriRepository.findById(id).orElseThrow();
    }

    public void sil(Long id) {
        uretimEmriRepository.deleteById(id);
    }
}
