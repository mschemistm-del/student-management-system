package on_my_own_taska_arraylist;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Scanner;

import static on_my_own_taska_arraylist.J01_ArrayList_MetotluYol.scanner;

public class J04_ArrayList {
    public static void main(String[] args) {
        /*
        Senaryo:
Bir öğretmensin ve sınıfındaki öğrencilerin listesini yöneten bir program yazman isteniyor. Ancak sistemin bazı akıllı kuralları olmalı:

Mükerrer Kayıt Engeli: Aynı isimde bir öğrenci listeye iki kez eklenemez.

Dinamik Güncelleme: Bir öğrencinin soyadı değişirse veya ismi yanlış yazıldıysa, eski ismini bulup yenisiyle değiştirmelisin.

Hızlı Arama: Bir öğrencinin sınıfta olup olmadığını tek komutla kontrol etmelisin.

Resmi Sıralama: Karne dönemi geldiği için listeyi alfabetik (A-Z) sıraya dizmelisin.
         */
     //BAŞLAT: ArrayList (Sınıf Listesi), Scanner (Giriş) ve boolean (Döngü Anahtarı) hazırla.
        ArrayList<String> SınıfListesi=new ArrayList<>(Arrays.asList("Ayşe Mutlu","Kerem Kutlu","Makbule İyi","Bahar Geldi"));
        Scanner sc=new Scanner(System.in);
        Boolean kabul=true;
        //DÖNGÜYÜ AÇ: while(devam) kapısını aç.
        while (kabul){
        System.out.println("\n 1:listele,2:ekle,3:çıkar 6:sınıf oluştu" );
        System.out.println("seçiminiz nedir?");
        int seçim=sc.nextInt();
        sc.nextLine();
        if (seçim==1){
            System.out.println("mevcut liste:"+SınıfListesi);

            /*
            KARAR VER (If-Else):

Seçim 1 (Ekle): İsmi al -> contains() ile kontrol et -> Varsa "Zaten var" de, yoksa add() ile ekle.

Seçim 2 (Güncelle): Eski ismi al -> indexOf() ile yerini (index) bul -> Eğer index -1 değilse (yani varsa), yeni ismi al ve set(index, yeniIsim) yap.

Seçim 3 (Sil): İsmi al -> remove(isim) ile listeden at.

Seçim 4 (Sırala): Collections.sort() ile listeyi A'dan Z'ye diz.

Seçim 6 (Çıkış): devam = false yap ve dükkanı kapat.

DİĞER: "Hatalı giriş, 6'ya basarak çıkabilirsin" mesajı ver.

BAŞA DÖN: Eğer devam hala true ise 3. adıma geri git.

BİTİR: Programı sonlandır.
             */
        } else if (seçim==2) {
            System.out.println("yeni öğrenci ismi");
            String yeniöğrenci=scanner.nextLine();
            SınıfListesi.add(yeniöğrenci);

            System.out.println(yeniöğrenci +":eklendi");


        } else if (seçim==3) {
            System.out.println("hangi öğrenci çıkacak");
            SınıfListesi.remove(2);
            System.out.println("güncel liste:"+ SınıfListesi);

        } else if (seçim==6) {
            System.out.println("sınıf listesi oluştu");
            Collections.sort(SınıfListesi);

                System.out.println("yeni sınıfınız:"+ SınıfListesi);


            }


        }

        }
}
