package com.fabrika.camsisefab.entity;


import jakarta.persistence.*;

@Entity
@Table(name = "urunler")
public class Urun {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String urunKodu;
    private String urunAdi;
    private String renk;
    private Double kapasite;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getUrunKodu() { return urunKodu; }
    public void setUrunKodu(String urunKodu) { this.urunKodu = urunKodu; }

    public String getUrunAdi() { return urunAdi; }
    public void setUrunAdi(String urunAdi) { this.urunAdi = urunAdi; }

    public String getRenk() { return renk; }
    public void setRenk(String renk) { this.renk = renk; }

    public Double getKapasite() { return kapasite; }
    public void setKapasite(Double kapasite) { this.kapasite = kapasite; }
}
