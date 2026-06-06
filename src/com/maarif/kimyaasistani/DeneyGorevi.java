package com.maarif.kimyaasistani;

public class DeneyGorevi extends Gorev{
    public DeneyGorevi(String baslik, String konu, String unite) {
        super(baslik, konu, unite);
    }

    @Override
    public double puanHesapla() {
        return 0;
    }



    // DeneyGorevi.java

    // 'extends Gorev' diyerek Gorev sınıfının özelliklerini miras alıyoruz


        // Bu sınıfa özel ek özellik: Deneyin video linki
        private String videoLink;

        // Kurucu metod (Constructor)
        public DeneyGorevi(String baslik, String konu, String unite, String videoLink) {
            // super() ile ana sınıfın (Gorev) constructor'ını çağırıyoruz
            super(baslik, konu, unite);
            this.videoLink = videoLink;
        }

        // Polimorfizm: Ana sınıftaki soyut metodu bu sınıfa özel dolduruyoruz
        @Override
        public void k12SistemineGonder() {
            System.out.println("--------------------------------------------------");
            System.out.println("[K12 - DENEY PAYLAŞIMI]");
            System.out.println("Ünite: " + getUnite());
            System.out.println("Deney Adı: " + getBaslik());
            System.out.println("İzlenecek Kaynak: " + videoLink);
            System.out.println("Durum: Maarif Modeli kazanımları k12 sistemine işlendi.");
            System.out.println("--------------------------------------------------");
        }

        // Gerekirse video linkine ulaşmak için getter
        public String getVideoLink() {
            return videoLink;
        }
    }

