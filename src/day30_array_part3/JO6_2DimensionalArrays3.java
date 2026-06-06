package day30_array_part3;

import java.util.Arrays;

public class JO6_2DimensionalArrays3 {
    public static void main(String[] args) {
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
        for (int j = 0; j < departman1.length; j++) {
            System.out.println(departman1[j]);
            //1.departman,1, kişi
            System.out.println(company[0][0]);
            //departman sayısı aşağında
            for (int i = 0; i < departman2.length; i++) {

                System.out.println(company[j] [i]);

            }

        }







    }
}
