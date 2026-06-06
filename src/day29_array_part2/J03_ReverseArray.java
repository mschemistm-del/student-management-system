package day29_array_part2;

import java.util.Arrays;

public class J03_ReverseArray {
    //method overloading ile int, double, string data tiplerini de kapsayınız

    public static void main(String[] args) {
        int[]num={1,2,3,4,5};
      String[] names={"ayse", "ece","keriman","bahar"} ;
        int [] numbers={12,34,56,78};
   /* int[] result= reverseArray(numbers);
        System.out.println(Arrays.toString(result));

    */
    }

    public static int[] reverseArray(int[] numbers) {
        //gelecek elmanları bilmediğimden new ile yeni yer ve hafıza açarım.
        int[] newArray=new int[numbers.length];
        int index=0;
        for (int i = numbers.length-1; i >=0 ; i--) {
            newArray[index++]=numbers[i];

        }
        System.out.println(Arrays.toString(newArray));
        return newArray;
    }
}
