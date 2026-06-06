package day30_array_part3;

import java.util.Arrays;

public class J05_2DimensionalArray2 {
    public static void main(String[] args) {
        //şirket oluştur

        String[][] company=new String[3][];
        //departmanları oluştur
        String[] departman1=new String[3];
        String[] departman2=new String[5];
        company[0]=departman1;
        company[1]=departman2;


        departman1[0]="Sami";
        departman2[0]="Arif";
        departman1[1]="Merve";
        departman2[1]="Harun";
        System.out.println(Arrays.deepToString(company));
        System.out.println("=============================");
        for (String s : departman1) {
            System.out.println(s);

        }
        System.out.println("===================");
        for (String[] eachDepartman : company) {
            for (String eachPerson : eachDepartman) {
                System.out.println(eachPerson);

            }


        }
    }








}
