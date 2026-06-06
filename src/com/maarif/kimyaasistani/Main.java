package com.maarif.kimyaasistani;

import java.util.ArrayList;

public class Main {

        public static void main(String[] args) {
            // Tüm görevleri tutacak polimorfik liste
            ArrayList<Gorev> ogretmenPlani = new ArrayList<>();

            // 1. Ünite: Kimya Bilimi Etkinlikleri
            ogretmenPlani.add(new OdevGorevi(
                    "Güvenlik Sembollerini Tanıma",
                    "Kimya Uygulamalarında İş Sağlığı",
                    "1. Ünite",
                    "25.04.2026"
            ));

            ogretmenPlani.add(new DeneyGorevi(
                    "Laboratuvar Malzemeleri Tanıtımı",
                    "Kimya Bilimi",
                    "1. Ünite",
                    "https://eba.gov.tr/video/kimya9"
            ));

            // Polimorfizm devrede: Tek döngü, farklı çıktılar!
            System.out.println(">>> MAARİF ASİSTANI K12 AKTARIMI BAŞLADI <<<\n");
            for (Gorev g : ogretmenPlani) {
                g.k12SistemineGonder();
            }

            // Planı dosyaya yazdır (Diğer öğretmenlerle paylaşmak için)
            System.out.println("\n>>> DOSYA OLUŞTURULUYOR <<<");
            DosyaServisi.planiKaydet(ogretmenPlani, "Maarif_Kimya_9_Unite1.txt");
        }
    }

