package com.maarif.kimyaasistani;

public class OdevGorevi extends Gorev{
    // OdevGorevi.java
    
        private String sonTarih;

        public OdevGorevi(String baslik, String konu,String ünite, String sonTarih) {
            super(baslik, konu,ünite);
            this.sonTarih = sonTarih;
            
        }

    @Override
    public double puanHesapla() {
        return 0;
    }

    @Override
        public void k12SistemineGonder() {
            System.out.println("K12 SİSTEMİ: " + getBaslik() + " ödevi sınıfa tanımlandı. Son tarih: " + sonTarih);
        }
    }

