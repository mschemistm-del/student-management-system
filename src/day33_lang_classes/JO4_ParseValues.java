package day33_lang_classes;

public class JO4_ParseValues {
    public static void main(String[] args) {
       String age="10";
       short s= (short) Integer.parseInt(age);
       //parse =primitive , yaniSadece bir değerdir. Hafiftir, hızlıdır.çıktı 5
        // valueOf metotmarlı tip olarak wrapper döner.Bir nesnedir.
        // İçinde metotlar olan süslü bir kutudur.çıktısı=	[ 5 ]
        /*
        parse (Saf Sayı): Birine marketten aldığın çıplak bir elmayı vermek gibidir.
        Hemen yenebilir, ekstra bir özelliği yoktur.
valueOf (Paketlenmiş Sayı): O elmayı şık bir kutuya koyup vermek gibidir.
Kutunun üzerinde "Hediye Kartı", "Yıkama Talimatı" gibi ekstra özellikler (metotlar) vardır.
         */
        //double fiyat = 9.78;
        //int tamFiyat = (int) fiyat; // Cast işlemi: (int) yazarak zorluyoruz.
        //
        //System.out.println(tamFiyat); // Çıktı: 9 (Ondalık kısım .78 çöpe gitti!)
        int sayi = 9;
        double ondalikliSayi = sayi; // Otomatik cast edildi, sonuç 9.0
        //yani cast edince sadece kalıba döküyor, zorlama va ve veri kaybı var. Ama parse de çözümlemek var

        System.out.println(s+1);




    }
}
