package day30_array_part3;

import java.util.Arrays;

public class J04_2DimensionalArray {

    public static void main(String[] args) {
       String[] depertman1={"A","B"};
       String[] depertman2={"C","D"};
       String[] depertman3={"E","F"};
       String[] depertman4={"G","H"};  //burası sadece string tek boyutlu
       String[] depertman5={"I","J"};
       String[] depertman6={"K","L"};
        System.out.println(Arrays.toString(depertman2));

                      //       0        1          3

       String[][] company1={depertman1,depertman2,depertman3};//iki boyutlu dizi
       String[][] company2={depertman4,depertman4,depertman4};
        System.out.println(Arrays.deepToString(company1));
                       //    string[]    string[]
        //iki boyutlu çünkü yukarıdki string, aşağıdaki string arrray

        String[][][] holding={company1,company2};//üç boyutlu dizi
        System.out.println(Arrays.deepToString(holding[0]));// HOLDİNGTEKİ İLK ŞİRKET(COMPANY1 )
        //Şimdi ilk şirkketeki ikinci departmanı yazalım
        System.out.println(Arrays.deepToString(holding[0][1]));
        System.out.println(holding[0][1][0]);
//sonucusu direk stringi işarat ettiği için array çağırmadık(holdingteki, c2.şirketteki birinci adam)

    }
}
