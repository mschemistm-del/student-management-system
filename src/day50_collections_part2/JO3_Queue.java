package day50_collections_part2;

import java.util.PriorityQueue;
import java.util.Queue;

public class JO3_Queue {
    public static void main(String[] args) {

        System.out.println("Dünyanın en güzel kızı="+"Meryem Bahar");


        Queue<String> queue=new PriorityQueue<>();
        /*neden new Queue<>() demedik — çünkü:
        Queue bir interface'dir public interface Queue<E> extends Collection<E> { ... }
        Interface'ler somut (concrete) değildir — doğrudan new Queue<>() diyemezsin
        Interface'den nesne örneklenemez (instantiate edilemez)PriorityQueue ise bir class'tır
        Queue interface'ini implement eder.Somuttur, new ile örneklenebilir
        Queue      →  "Araç" (kavram, tarif)
         PriorityQueue  →  "Toyota Corolla" (gerçek, sürebileceğin nesne)
         "Bir araç al" diyebilirsin ama sokağa çıkıp aracın kendisini sürmek için Toyota Corolla gibi somut bir şey lazım.
         Sol taraf (referans tipi) → Queue interface ✅
        Sağ taraf (nesne oluşturma) → PriorityQueue class ✅
         Bu pattern'e "programa interface'e göre yaz" denir — Java'nın temel OOP prensiplerindendir.

         */

        System.out.println("queue.add(\"sml\") = " + queue.add("sml"));
        System.out.println(queue.offer("slm"));
       // System.out.println(queue.add(null)); null olan bir şeyi kullanmaya çalıştığında Java bunu fırlatır.PriorityQueue null değer kabul etmez!
        //Çünkü PriorityQueue elemanları sıralamak zorundadır. null'u neyle karşılaştıracak? Bilemez → patlar.

        System.out.println(queue);
        System.out.println(queue.poll());//poll kuyrruktaki son elemanı çıkarırı ve kuyrultan çıkanı yazar.ilk giren ilk çıkar
        System.out.println(queue);
        System.out.println(queue.remove());
        System.out.println(queue);
        //System.out.println(queue.remove());
        //System.out.println(queue);
        System.out.println(queue.poll());
        System.out.println(queue);
        //exception atmasın diye remove yerine poll kullan null versin
        System.out.println(queue.add("ayse"));
        System.out.println(queue.add("asude"));
        System.out.println(queue.add("meryem"));
        System.out.println(queue);
        System.out.println(queue.offer("can"));
        System.out.println(queue);

    }
}
