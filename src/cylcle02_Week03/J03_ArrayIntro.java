package cylcle02_Week03;

import com.sun.tools.javac.Main;

import java.util.Arrays;

public class J03_ArrayIntro {

    public static void main(String[] args) {

        String[] group = {"Ahmet", "Mehmet", "Ayse", "Bahar"};
        for (int i = 0; i < group.length; i++) {
            System.out.println(group[i]);
        }
        String[] group2 = new String[10];
        System.out.println(group[3]);
        System.out.println(group.length);
        group2[0]="semra";
        group2[4]="yıldız";
        System.out.println(Arrays.toString(group));



    }
}
