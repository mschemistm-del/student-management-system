package com.maarif.kimyaasistani;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class DosyaServisi {

        public static void planiKaydet(ArrayList<Gorev> planListesi, String dosyaAdi) {
            try (FileWriter writer = new FileWriter(dosyaAdi)) {
                writer.write("--- MAARİF MODELİ KİMYA 9. SINIF ÇALIŞMA PLANI ---\n\n");
                for (Gorev g : planListesi) {
                    writer.write("Ünite: " + g.getUnite() + "\n");
                    writer.write("Etkinlik: " + g.getBaslik() + "\n");
                    writer.write("---------------------------\n");
                }
                System.out.println("Sistem: Plan '" + dosyaAdi + "' adıyla kaydedildi.");
            } catch (IOException e) {
                System.out.println("Hata: Dosya oluşturulamadı.");
            }
        }
    }

