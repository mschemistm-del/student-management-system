package day_14_fourthWeek_Recap;

import javax.swing.*;

public class JP_02_Triangle {
    public static void main(String[] args) {

/*        System.out.print("#");
        System.out.print("#");
        //1. satır bitti
        System.out.println();
        System.out.print("#");
        System.out.print(" ");
        System.out.print("#");
        //3.satır başlasın
        System.out.println();
        System.out.print("#");
        System.out.print("  ");
        System.out.print("#");
        //4. satır
        System.out.println();
        System.out.print("#");
        System.out.print("    ");
       System.out.print("#");
*/
        for (int i = 1; i <=7 ; i++) {
            System.out.println();
            System.out.print("#");
            for (int j = 1; j <=i ; j++) {
                System.out.print(" ");
            }
            System.out.print("#");
        }
    }

}
