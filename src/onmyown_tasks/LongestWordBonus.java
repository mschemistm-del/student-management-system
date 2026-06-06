package onmyown_tasks;

import java.util.ArrayList;

public class LongestWordBonus {
    public static void main(String[] args) {
        String[] words = {"regrets", "visualize", "mistake", "collacations", "comprohensum"};
        //önce ez uzun kelime kaç karakter onu bul
        int maxLength = 0;
        for (String word : words) {
            if (word.length() >= maxLength) {
                maxLength = word.length();
            }
        }
        //aynı uzunluktaki tüm kelimleri topla
        ArrayList<String> longestWords = new ArrayList<>();
        for (String word : words) {
            if (word.length() >= maxLength) {
                longestWords.add(word);
            }
            System.out.println("longestWords = " + longestWords);
            System.out.println("maxLength = " + maxLength);


        }
    }
}
