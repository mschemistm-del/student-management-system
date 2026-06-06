package day32_array_part_5;

import java.util.Arrays;

public class JO2_extra_MissingNumber {
     /*task: write a method that takes  ana array (nums) containing  n distingt numbers, in the
    range [ 0,n]  and returns the only number in the range taht is missinng from the array
    // 0 1 2 3 4 5 6 7 8
    //0 1 2 3 5 6 7 8 8 9

         */
     public static void main(String[] args) {
         int[] array = {0,1}; //veriable
         Arrays.sort(array); // sırala
         for (int i = 0; i < array.length-1; i++) { //tek tek kontrol et ,length-1 yazmamızın sebebi ikili ikili
            // kontrol ediyoruz ya sondaki boşa çıkmasın diye
             int current = array[i+1];
             int next = array[i + 1];
             if (next - current != 1) {
                 System.out.println(current + 1);
             }


         }


     }}