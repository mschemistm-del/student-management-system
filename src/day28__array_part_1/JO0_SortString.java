package day28__array_part_1;

import java.lang.reflect.Array;
import java.util.Arrays;

public class JO0_SortString {
    public static void main(String[] args) {
       String [] letters={"b","a","D","K"} ;
        Arrays.sort(letters);
        System.out.println(Arrays.toString(letters));//büyük harfler küçük harflerden önce gelir, ascii de
        for (int i = 0; i < letters.length; i++) {
            letters[i]=letters[i].toLowerCase();

        }
        Arrays.sort(letters);
        System.out.println(Arrays.toString(letters));







    }
}
