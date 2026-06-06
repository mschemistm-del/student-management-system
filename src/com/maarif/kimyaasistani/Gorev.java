package com.maarif.kimyaasistani;

public abstract class Gorev {
    // Gorev.java
        private String baslik;
        private String konu;
        private String unite;

        public Gorev(String baslik, String konu, String unite) {
            this.baslik = baslik;
            this.konu = konu;
            this.unite = unite;
        }

    public abstract double puanHesapla();

    // Bu metod her alt sınıfta (Ödev, Deney vb.) farklı çalışacak (Polimorfizm)
        public abstract void k12SistemineGonder();

        // Getters
        public String getBaslik() { return baslik; }
        public String getKonu() { return konu; }
        public String getUnite() { return unite; }
    }

