package on_my_own_taska_arraylist;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class J03_MENU {
    public static void main(String[] args) {
        //If the user enters a number that is not an option on the menu, display the below
        //message and menu.
        ArrayList<String> menu = new ArrayList<>(Arrays.asList("hamburger", "patates", "kebep", "dürüm"));
        Scanner scanner = new Scanner(System.in);
        boolean mutfakAcik = true;
        while (mutfakAcik) {
            // Başlangıçta menüyü bir kere gösterelim
            // Bu değişken "Mutfak açık mı?" demek. True ise mutfak çalışıyor.


            System.out.println("--- LOKANTA SİPARİŞ PANELİNE HOŞGELDİNİZ ---");

            while (mutfakAcik) {
                System.out.println("\nİşlem Seçin: (1:Listele, 2:Yeni Sipariş, 3:Sipariş Değiştir, 6:Kapat)");
                System.out.print("Seçiminiz: ");

                int secim = scanner.nextInt();
                scanner.nextLine(); // Sayıdan sonraki Enter'ı temizle (Sipariş adı girerken hata almamak için)

                if (secim == 1) {
                    // SİPARİŞLERİ GÖRÜNTÜLE
                    System.out.println("Şu anki Sipariş Listesi: " + menu);
                }
                else if (secim == 2) {
                    // YENİ SİPARİŞ AL (Add)
                    System.out.print("Müşteri ne istiyor? ");
                    String yeniYemek = scanner.nextLine();
                    menu.add(yeniYemek);
                    System.out.println(yeniYemek + " mutfağa iletildi.");
                }
                else if (secim == 3) {
                    // HATALI SİPARİŞİ DÜZELT (Set - Modify)
                    System.out.print("Kaçıncı sıradaki siparişi değiştireceğiz? ");
                    int sira = scanner.nextInt();
                    scanner.nextLine(); // Yine sayı aldık, yine temizledik.

                    if (sira > 0 && sira <= menu.size()) {
                        System.out.print("Doğru yemek adını girin: ");
                        String dogruYemek = scanner.nextLine();

                        // Kullanıcı 1 derse Java 0. kutuya (index) bakar
                        menu.add(sira - 1, dogruYemek);
                        System.out.println("Sipariş güncellendi.");
                    } else {
                        System.out.println("Hata: " + sira + ". sırada bir sipariş yok!");
                    }
                }
                else if (secim == 6) {
                    // DÜKKANI KAPAT (Exit)
                    System.out.println("Mutfak kapanıyor, iyi akşamlar!");
                    mutfakAcik = false; // Anahtarı kapatınca döngü biter.
                }
                else {
                    // YANLIŞ TUŞA BASILIRSA (Dökümandaki 8 girme durumu)
                    System.out.println("Geçersiz işlem! Çıkmak için 6'ya basın.");
                }
            }
        }
    }
    }