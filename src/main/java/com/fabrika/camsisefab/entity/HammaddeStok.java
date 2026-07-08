package com.fabrika.camsisefab.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "hammadde_stok")

public class HammaddeStok {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String hammaddeAdi;
    private Double mevcutMiktar;
    private Double kritikSeviye;
    private String birim;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getHammaddeAdi() { return hammaddeAdi; }
    public void setHammaddeAdi(String hammaddeAdi) { this.hammaddeAdi = hammaddeAdi; }

    public Double getMevcutMiktar() { return mevcutMiktar; }
    public void setMevcutMiktar(Double mevcutMiktar) { this.mevcutMiktar = mevcutMiktar; }

    public Double getKritikSeviye() { return kritikSeviye; }
    public void setKritikSeviye(Double kritikSeviye) { this.kritikSeviye = kritikSeviye; }

    public String getBirim() { return birim; }
    public void setBirim(String birim) { this.birim = birim; }
}
