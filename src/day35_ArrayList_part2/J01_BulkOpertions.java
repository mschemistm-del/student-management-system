package day35_ArrayList_part2;

import java.util.ArrayList;
import java.util.Arrays;

public class J01_BulkOpertions {
    public static void main(String[] args) {
        //zorunlu isteğe bağlı String

        ArrayList<String> languages=new ArrayList<String>();

        languages.add("");
        System.out.println(languages);
        languages.add("C>4½7{[9]");
        System.out.println(languages);
        languages.addAll( Arrays.asList("python","Java","kotlin","C","kotlin"));
        System.out.println("languages="+languages);
        /*
        Şu an kodunda ArrayList ve Arrays aynı paketten (java.util) geliyor.
        İstersen ikisini tek satırda şöyle de çağırabilirsin:
import java.util.*; (Bu, util klasöründeki her şeyi getir demektir.)
         */
         languages.contains("Ruby");
        System.out.println("languages.contains(\"Ruby\")="+languages.contains("Ruby"));
        System.out.println(languages.contains("Ruby")&&languages.contains("C")&& languages.contains("kotlin"));
     boolean result=languages.containsAll(Arrays.asList("cfg","python"));
        System.out.println(result);

        languages.remove("C");
        System.out.println(languages);
        languages.removeAll(Arrays.asList("kotlin"));// birden fazla işem için hem all demeli arrays.asList yapmalıısn
        System.out.println(languages);
        languages.retainAll(Arrays.asList("Java") );//ŞU HARİÇ HEPSİNİ SİL
        System.out.println(languages);


    }
}
