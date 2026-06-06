package day28__array_part_1;

import java.util.Arrays;

public class J01_DeclareArray {
    public static void main(String[] args) {

     int [] scores;
     // diziler oluşturulurken ne kadar yer ayrılacağını baştan söylemek lazım
        scores=new int[3];   // tanımlamayı int[]scores={1,2,3,4}; şeklinde de tek satırda yapabliriz
          scores[0]=90;
           scores[1]=80;
           scores[2]=100;
        System.out.println(Arrays.toString(scores));
        for (int i = 0; i < 3; i++) {
            System.out.println(i);
            System.out.println("===================");
            String[]names={"Ayşe","Bahar","Meryem","rabia"};
            int[]numbers={1,2,3,4,5};
            System.out.println(Arrays.toString(numbers));
            System.out.println(names[2]);


        }








    }


}