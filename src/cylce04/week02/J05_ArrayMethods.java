package cylce04.week02;

import java.util.Arrays;

public class J05_ArrayMethods {
    public static void main(String[] args) {
        char [] letters= {'a','b','c','d'};
        System.out.println(letters.length);
        char [] clone=letters.clone();
        System.out.println(letters.clone());
        System.out.println(clone.length);
        System.out.println(".........................");
        letters[0]='k';
        System.out.println("letter = " + letters[0]);
        System.out.println(clone[0]);
        System.out.println("........................");
        char[]temp=letters;
        System.out.println(temp[0]);
       char[] chars= Arrays.copyOf(letters, 7);
       Arrays.sort(letters);
        System.out.println(Arrays.toString(chars));

    }
}
