package onmyown_tasks;

import java.util.Arrays;

public class JO5_Numbers {
    /*Write a Java program to store numbers 1 to 10 in an array using for loop. Then
write another for loop to multiply each member of the array by 19, this way you
will get a multiplication table of 19 stored in the above array. Finally, write
another for loop to print all the array elements

     */


    public static void main(String[] args) {
        int[]numbers={1,2,3,4,5,6,7,8,9,10};
        int num=19;
        for (int i = 0; i < numbers.length; i++) {

        }
        for (int i = 0; i < numbers.length; i++) {
                numbers[i] = numbers[i] * num;

        }
        System.out.println(num + " Sayısının  Çarpım Tablosu:");

            System.out.println(Arrays.toString(numbers));



    }
}
