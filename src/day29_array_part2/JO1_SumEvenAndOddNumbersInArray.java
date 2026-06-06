package day29_array_part2;

import java.util.Arrays;
//iki metot yazalım  sayı ddizisindeki çift ve tek sayıları ayrı ayrı toplayan
//bir metot yazın çift sayıların toplamı tek sayıların toplamından büyükse true yoksa false olsun
public class JO1_SumEvenAndOddNumbersInArray {
    public static void main(String[] args) {
        int[] numbers = {12, 45, 23, 12, 1};
        System.out.println(Arrays.toString(numbers));
        int evenResult = sumEven(numbers);
        System.out.println("EvenResult=" + evenResult);

        int oddResult = sumOdd(numbers);
        System.out.println("OddResult="+oddResult);
    boolean result=compareSumOfEvenAndOdd(numbers);
    }

    public static boolean compareSumOfEvenAndOdd(int[] numbers) {
       return sumEven(numbers)>=sumOdd(numbers) ? true:false;





    }

    public static int sumEven(int[] numbers) {
        int sumEven = 0;

        for (int number : numbers) {
            if (number % 2 == 0) {
                int number1 = number;
                sumEven += number;
            }
        }
        return sumEven;
    }

    public static int sumOdd(int[] numbers) {
        int sumOdd = 0;

        for (int number : numbers) {
            if (number % 2 != 0) {
                int number1 = number;
                sumOdd += number;

            }
        }
        return sumOdd;
    }
}