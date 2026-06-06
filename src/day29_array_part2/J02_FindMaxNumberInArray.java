package day29_array_part2;

import java.util.Arrays;

public class J02_FindMaxNumberInArray {
    public static void main(String[] args) {
        int[] numbers={3,5,7,13};
        int result=findMax(numbers);
        System.out.println(result);
        int result2=findMin(numbers);
        System.out.println(result2);
    }

    public static int findMax(int[] numbers) {
       int max= numbers[0];
       for(int number:numbers){
         if (number>max){
             max=number;
       }

       }
       return max;

    }

    public static int findMin(int[] numbers){
        Arrays.sort(numbers);
       return numbers[0];
    }
}
