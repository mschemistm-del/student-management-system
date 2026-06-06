package day34_arraylist_part1;

import java.util.ArrayList;
import java.util.Arrays;

public class J01_ArrayListIntro {
    public static void main(String[] args) {
        int [] array=new int[5];
        System.out.println(Arrays.toString(array));
        // veya
        int [] array2={10,20,30,40};
        System.out.println(Arrays.toString(array2));
        // ekleme yapmak için
       // array2[4]=90;
        //veya
        int [] array3= Arrays.copyOf(array2,array2.length+1);
        array3[4]=90;
        System.out.println(Arrays.toString(array3));
        /*
        Normal Array (int[])
Boyut	Sabittir (Bir kez 4 dedin mi, bitti).
Esneklik	Eleman silmek veya araya eklemek çok zordur.
Veri Tipi	Hem primitive (int) hem nesne alabilir.
ArrayList (ArrayList<Integer>) ise
Dinamiktir (Sen ekledikçe kendi büyür).
add(), .remove() gibi metotlarla çok kolaydır.
Sadece Nesne (Integer, String) alabilir
         */
//Jenerik yapı <>sayesinde Java'ya şunu dersin:
//"Bu liste bir torbadır ama SADECE Elma (<Apple>) girebilir.
// Yanlışlıkla armut koymaya çalışırsam beni daha kodu yazarken uyar!"
        ArrayList<String> arrayList=new ArrayList<>();
        System.out.println(arrayList);
        ArrayList<String>list=new ArrayList<>(Arrays.asList("KİRAZ","SEFTALI","ELMA"));
        System.out.println(list);
        ArrayList<Integer> integers=new ArrayList<>(Arrays.asList(12,23,34));
        //otomotik objeye doldurup öyle verdi
        System.out.println(integers);
        for (Integer each : integers) {
            System.out.println(each);// alta alta yazdırmak için

        }








    }
}
