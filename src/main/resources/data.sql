INSERT INTO urunler (urun_kodu, urun_adi, renk, kapasite)
VALUES ('SS-500', 'Standart Su Şişesi', 'Şeffaf', 500);
INSERT INTO urunler (urun_kodu, urun_adi, renk, kapasite)
VALUES ('PS-250', 'Parfüm Şişesi', 'Şeffaf', 250);
INSERT INTO urunler (urun_kodu, urun_adi, renk, kapasite)
VALUES ('SD-330', 'Soda Şişesi', 'Yeşil', 330);

INSERT INTO hammadde_stok (hammadde_adi, mevcut_miktar, kritik_seviye, birim)
VALUES ('Kuvars Kumu', 50000, 5000, 'kg');
INSERT INTO hammadde_stok (hammadde_adi, mevcut_miktar, kritik_seviye, birim)
VALUES ('Soda Külü', 20000, 2000, 'kg');
INSERT INTO hammadde_stok (hammadde_adi, mevcut_miktar, kritik_seviye, birim)
VALUES ('Kireçtaşı', 15000, 1500, 'kg');

INSERT INTO uretim_emirleri (siparis_no, hedef_miktar, gerceklesen_miktar, durum, baslangic_tarihi, urun_id)
VALUES ('SP-001', 1000, 950, 'Devam Ediyor', '2026-05-11', 1);
INSERT INTO uretim_emirleri (siparis_no, hedef_miktar, gerceklesen_miktar, durum, baslangic_tarihi, urun_id)
VALUES ('SP-002', 5000, 3000, 'Devam Ediyor', '2026-05-04', 2);
INSERT INTO uretim_emirleri (siparis_no, hedef_miktar, gerceklesen_miktar, durum, baslangic_tarihi, urun_id)
VALUES ('SP-003', 2000, 2000, 'Bitti', '2026-04-28', 3);