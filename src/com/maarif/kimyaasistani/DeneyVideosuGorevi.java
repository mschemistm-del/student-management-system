package com.maarif.kimyaasistani;

// DeneyVideosuGorevi.java
public class DeneyVideosuGorevi extends Gorev {
    private String videoUrl;

    public DeneyVideosuGorevi(String baslik, String konu, String unite, String videoUrl) {
        super(baslik, konu, unite);
        this.videoUrl = videoUrl;
    }

    @Override
    public double puanHesapla() {
        return 0;
    }

    @Override
    public void k12SistemineGonder() {
        System.out.println("K12 SİSTEMİ: " + getBaslik() + " deney videosu izleme görevi gönderildi. URL: " + videoUrl);
    }
}
