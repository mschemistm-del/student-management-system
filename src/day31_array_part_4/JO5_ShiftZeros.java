package day31_array_part_4;

import java.util.Arrays;

public class JO5_ShiftZeros {
    /*
    Parametre olarak bir integer dizisi alan, içerisindeki sıfırlar hariç,tüm elemenalrın
    sırasını korurken sıfırı en sona alan  ve bu yeni arrayi döndüren (return)
     */
    public static void main(String[] args) {
        int[] input={0,1,0,3,12};
        int []newArray=new int[input.length];
        System.out.println(Arrays.toString(newArray));
        int index=0;
        for (int each : input) {
            if (each!=0){
                newArray[index++]=each; //each değerini newArray dizisinin
                // index numaralı yerine koy ve sonra index’i 1 artır.
            }

        }
        System.out.println(Arrays.toString(newArray));
    }
}
