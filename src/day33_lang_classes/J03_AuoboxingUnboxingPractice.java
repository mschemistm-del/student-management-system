package day33_lang_classes;

import java.util.Arrays;

public class J03_AuoboxingUnboxingPractice {
    public static void main(String[] args) {
        Integer[] array=new Integer[5];
        System.out.println(Arrays.toString(array));
        array[0]=10;
        array[1]=20;
        array[2]=30;
        array[3]=40;
        array[4]=50;

        System.out.println(Arrays.toString(array));
        for (Integer integer : array) {
            int value=integer;
            System.out.println(value);

        }




    }
}
