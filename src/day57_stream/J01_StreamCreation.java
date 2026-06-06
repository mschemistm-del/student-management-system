package day57_stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class J01_StreamCreation {
    public static void main(String[] args) {
        //arrays den stream oluştrma
        String[]array={"S","L","M"};
        
        Stream<String> arrayStream= Arrays.stream(array);
        //create stream from collection
        
        List<String> list=Arrays.asList("S","L","M");
        Stream<String>stream=Stream.of("S","L","M");

        System.out.println(list);
        Stream<String> stream1=Stream.of("klm","kgt");
        System.out.println(stream1);
        /*
        Stream için "Fabrika Bandı" demiştik, "Depo" değil.

Sen System.out.println(stream1) dediğinde, Java'ya "Bana bu fabrika bandının kendisini yazdır" demiş oluyorsun.
 Java da sana içindeki ürünleri değil, o bandın hafızadaki adresini (teknik adıyla referansını) yazdırıyor.
 Stream bir Collection (List/Set) olmadığı için içinde hazırda bekleyen, hemen yazdırılabilir bir veri tutmaz.

İçindeki Elemanları ("klm", "kgt") Nasıl Görebilirsin?
Bandın üzerindeki elemanları görmek istiyorsan, Terminal İşlemi kullanarak o bandı çalıştırman ve elemanları ya
 ekrana akıtman ya da bir kutuya (Listeye) toplaman gerekir.
         */
        List<String> liste = stream1.collect(Collectors.toList());
        System.out.println("Liste = " + liste);


        
    }
}
