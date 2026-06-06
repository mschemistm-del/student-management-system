package day26_string_example;

import java.awt.datatransfer.StringSelection;

public class JO6_Unique {

    public static void main(String[] args) {
     String sentence="Programmers are the wizards of the future future";
     String word="future";
     uniqueWord(sentence,word);
    /* String str1="aba";
        System.out.println(str1.indexOf("a"));
        System.out.println(str1.lastIndexOf("a"));
        String str2="abx";
        System.out.println(str2.indexOf("a"));
        System.out.println(str2.lastIndexOf("a"));
    */


    }

    public static void uniqueWord(String sentence, String word) {
        if (!sentence.contains(word)){  // ! ile kelime yoksa dedik
            System.out.println("aradığınız kelime yok");
            return ;
        }
        if (sentence.indexOf(word)==sentence.lastIndexOf(word)){
            System.out.println("it is unique");

        }else {
            System.out.println("it is dublicate");
        }
    }
}
