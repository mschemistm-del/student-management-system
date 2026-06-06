package com.maarif.kimyaasistani;

public class BrosurEtkinligi extends Gorev implements Degerlendirilebilir {

    private int kaynakKullanimi;
    private int ozgunlukNetlik;
    private int akicilik;
    private int kimyaIliskisi;
    private int grupIletisimi;

    // Constructor (Yapıcı Metod)
    public BrosurEtkinligi(String baslik, String konu, String unite) {
        super(baslik, konu, unite);
    }

    // Bu metod yeterli, parametreli olanı silebiliriz çünkü
    // Android'de önce puanları girip sonra bu metodu çağıracağız.
    public void puanlariGir(int k1, int k2, int k3, int k4, int k5) {
        this.kaynakKullanimi = k1;
        this.ozgunlukNetlik = k2;
        this.akicilik = k3;
        this.kimyaIliskisi = k4;
        this.grupIletisimi = k5;
    }

    @Override
    public double puanHesapla() {
        int toplamRawPuan = kaynakKullanimi + ozgunlukNetlik + akicilik + kimyaIliskisi + grupIletisimi;
        return (toplamRawPuan / 20.0) * 100;
    }

    @Override
    public void k12SistemineGonder() {
        System.out.println("[K12 - PERFORMANS] Broşür etkinliği notu (" + puanHesapla() + ") sisteme yüklendi.");
    }
}