package day23_String_part2;

import java.util.Scanner;

public class JO8_UseCharAt {
    public static void main(String[] args) {
     //kelime dışarıdan alınacak
        System.out.println("bir kelime giriniz");

        Scanner scanner=new Scanner(System.in);

        String word=scanner.next(); //String=sequence of cracters


     //karakterler tek tek alınacak
        System.out.println(word.charAt(0));
        System.out.println(word.charAt(1));
        System.out.println(word.charAt(3));
        System.out.println(word.charAt(4)); // BURADA TEK TEK YAZILIR
        for (int i = 0; i < word.length(); i++) { // KELİMEDEKİ HARFLERİ TEK TEK YAZMANIN SONUCU
            System.out.print(word.charAt(i)+" ");
            for (int j = 0; j < word.length(); j++) {
                System.out.println(word.charAt(j));

            }

        }


     //sonra aralarına boşluk koyulacak





    }




}
