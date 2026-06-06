package day35_ArrayList_part2;

import java.util.ArrayList;
import java.util.Arrays;

public class JO2_ArrayToArrayList {
    public static void main(String[] args) {
        String [] food={"peynir","reçel","Elma","Ekmek" };
        ArrayList<String> List=new ArrayList<>(Arrays.asList(food)); //for gerekmeden listeye bir şey eklemek için
        List.add("bal");
       /* for (String each : food) {
            List.add(each);

       */
        System.out.println("List="+List);

        //Arrayi aarraylist e dönüştürüyoruz.
//tekrar array e dönüştürelim
        String [] array2=new String[List.size()];
        for (int i = 0; i < array2.length; i++) {
            array2[i]=List.get(i);


        }
        System.out.println(Arrays.toString(array2));






    }

        //neden böyle bir ihtiyaç var,sonradan ekleme ve çıkarma yapmak için







    }

