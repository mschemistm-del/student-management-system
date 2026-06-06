package day32_array_part_5;

import java.util.Arrays;

public class JO2_MissingNumber {
    /*task: write a method that takes  ana array (nums) containing  n distingt numbers, in the
    range [ 0,n]  and returns the only number in the range taht is missinng from the array
    // 0 1 2 3 4 5 6 7 8
    //0 1 2 3 5 6 7 8 8 9

         */
    public static void main(String[] args) {
        int [] array={3,0,1}; //veriable
        Arrays.sort(array); // sırala
        for (int i = 0; i <array.length ; i++) { //tek tek kontrol et
            if (i!=array[i]){      //sırada eksik sayı varsa o sayı sonuçtur
                System.out.println(i);
                break;
            }

        }




    }




}
