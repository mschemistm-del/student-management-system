package day55_eightteenth_recap;

import java.util.Random;
import java.util.function.Supplier;

public class J01_RandomPaswordGenerator {
    public static void main(String[] args) {
        String password=" ";
        int countOfChar=8;//8 haneli bir şifre
        for (int i = 0; i < countOfChar; i++) {
            //"Bana bir Character üret" diyen işlevsel arayüz =Supplier <Character>                                           //0 ile 104 dahil sayı üretir
            //Bu üreticiyi tutan değişkenin adı =randomChar
            //= Sağdaki lambda'yı randomChar'a ata
            //() Parametre almıyor — Tedarikçi=supplier zaten parametre almıyor
           // ->Lambda operatörü — "şunu yap" demek


            Supplier <Character> randomChar=()->(char)(new Random().nextInt(138)+33);
            /*new Random()          → yeni bir Random nesnesi oluştur
             .nextInt(138)         → 0-138 arası rastgele bir sayı üret
               + 33                  → 33 ekle → sonuç: 33-138 arası
              (char)(...)           → bu sayıyı ASCII karaktere çevir
              randomChar.get()   →  Supplier'ı tetikle, Character üret
               password +=        →  üretilen karakteri şifrenin sonuna ekle
             */
            password+=randomChar.get();



        }
        System.out.println(password);
    }
}
