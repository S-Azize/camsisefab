package com.fabrika.camsisefab.entity;
import jakarta.persistence.*;
import java.time.LocalDate;
@Entity
@Table(name = "uretim_emirleri")
public class UretimEmri {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String siparisNo;
    private int hedefMiktar;
    private int gerceklesenMiktar;
    private String durum;
    private LocalDate baslangicTarihi;

    @ManyToOne
    @JoinColumn(name = "urun_id")
    private Urun urun;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getSiparisNo() { return siparisNo; }
    public void setSiparisNo(String siparisNo) { this.siparisNo = siparisNo; }

    public int getHedefMiktar() { return hedefMiktar; }
    public void setHedefMiktar(int hedefMiktar) { this.hedefMiktar = hedefMiktar; }

    public int getGerceklesenMiktar() { return gerceklesenMiktar; }
    public void setGerceklesenMiktar(int gerceklesenMiktar) { this.gerceklesenMiktar = gerceklesenMiktar; }

    public String getDurum() { return durum; }
    public void setDurum(String durum) { this.durum = durum; }

    public LocalDate getBaslangicTarihi() { return baslangicTarihi; }
    public void setBaslangicTarihi(LocalDate baslangicTarihi) { this.baslangicTarihi = baslangicTarihi; }

    public Urun getUrun() { return urun; }
    public void setUrun(Urun urun) { this.urun = urun; }
}
