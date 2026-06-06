package day52_generics_enums.enums;

import java.util.Arrays;

public class J01_TestEnum {
    public static void main(String[] args) {
        String day1="pazartesi";
        String day2="SALI";
        System.out.println("day1 = " + day1);
        System.out.println("day2 = " + day2);
        System.out.println("DayOfWeeek.day1 = " + DayOfWeeek.day1);
        System.out.println("DayOfWeeek.day2 = " + DayOfWeeek.day2);
        System.out.println("DayOfWeeek.day3 = " + DayOfWeeek.day3);

        System.out.println("ProjectsStatius.values() = " + Arrays.toString(ProjectsStatius.values()));
        System.out.println(ProjectsStatius.ONHOLD.getValue());
        // Enum = sabit değerler listesi
// Yanlış yazımı engeller, otomatik tamamlama çalışır


        Day day=Day.pazartesi;
        switch (day){
             case pazartesi:
                 System.out.println("pazartesi");
                 break;

             case salı:
                 System.out.println("salı");
                 break;
         }



    }
}
