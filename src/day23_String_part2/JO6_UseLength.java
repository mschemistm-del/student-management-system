package day23_String_part2;

import java.util.Locale;

public class JO6_UseLength {
    public static void main(String[] args) {
        //kelimedeki karakter sayısınca kelimeyi tekrarla

        String word="munevver";
        int length = word.length();
        for (int i = 0; i <=length; i++) {
            System.out.println(word);
            System.out.println(word.toUpperCase(Locale.ROOT));
            System.out.println("Munevver word has length:"+ length  + "letter");







        }



    }






}
