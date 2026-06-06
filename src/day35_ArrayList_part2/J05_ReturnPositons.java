package day35_ArrayList_part2;

import java.util.ArrayList;

public class J05_ReturnPositons {
    public static void main(String[] args) {
        String[] array = {"A", "B", "A", "A", "C", "D", "E"};
        // 2. ADIM: Metodu çağırıyoruz ve dönen listeyi 'positions' değişkenine aktarıyoruz.
        ArrayList<Integer> positions = returnPositions(array, "A");

        System.out.println("Aranan elemanın bulunduğu indeksler: " + positions);

    }



    public static ArrayList<Integer> returnPositions(String[] array, String a) {
        // AMAÇ: Bulduğumuz sonuçları içine koyacağımız esnek bir "sepet" (liste) oluşturmak.
        ArrayList<Integer>positions=new ArrayList<Integer>();

// AMAÇ: Dizinin başından sonuna kadar tüm elemanları tek tek kontrol etmek.
        for (int i = 0; i < array.length; i++) {
            // (Opsiyonel): O an hangi elemana baktığımızı konsolda görmek için yazdırıyoruz.
            System.out.println(array[i]);
            // AMAÇ: "Baktığım bu eleman, benim aradığım 'a' değerine eşit mi?" kontrolü.
         if (array[i].equals(a)){
             // AMAÇ: Eğer eşleşme varsa, yerini listeye ekle.
             // i+1 yapıyoruz çünkü yazılımda sayma 0'dan başlar, biz insan dilindeki (1. sıra) karşılığını istiyoruz.

             positions.add(i+1);


         }

        }
        // AMAÇ: Topladığımız tüm konum bilgilerini, metodu çağıran ana merkeze (main) geri göndermek.n
        return positions;
    }

}

