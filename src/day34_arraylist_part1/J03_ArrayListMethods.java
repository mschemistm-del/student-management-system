package day34_arraylist_part1;

import java.util.ArrayList;

public class J03_ArrayListMethods {
    public static void main(String[] args) {
        ArrayList<Integer> numbers=new ArrayList<>();
        numbers.add(12);
        numbers.add(32);
        numbers.add(42);
        numbers.add(52);
        System.out.println("number="+numbers);
        for (int i = 0; i < numbers.size(); i++) {
            numbers.remove(i);
            System.out.println(numbers);
            //i = 1): i artık 1 oldu. Java yeni listenin 1. indeksine bakıyor.
            // Yeni listede 1. indekste kim var? 42. Onu siliyor!
            // (Yani 32'yi atladı çünkü 32 artık 0. indekse düştü). Liste artık [32, 52].
            //REMOVE METODU FOR İLE KULLNAMAK MANTIKSIZ
            numbers.removeIf(k->k<40);
            System.out.println(numbers);

            ArrayList<String> isimler=new ArrayList<>();
            isimler.add("ECE");
            isimler.add("MEHMET");
            isimler.add("AYSE");
            isimler.add("BAHAR");
            isimler.add("ECEM");
            isimler.add(" ");
            System.out.println(isimler);
            isimler.removeIf(e->e.contains("E"));

            System.out.println(isimler);
            isimler.removeIf(String::isBlank);
            System.out.println(isimler);
            //numbers.remove(4) 4 deki gider ama numbers.remove(ınteger.valueOf(4) dersek değeri yani direk 4ü siler


        }








    }
}
