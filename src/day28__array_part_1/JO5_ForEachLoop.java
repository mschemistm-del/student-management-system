package day28__array_part_1;

public class JO5_ForEachLoop {
    public static void main(String[] args) {
        int[] numbers = {1, 2, 3, 4, 5};
        /*for (int i = 0; i < numbers.length ; i++) {
            System.out.println(numbers); //yerleri


        for (int each : numbers) {
            System.out.println(each);//kendileri, her biri
            */
        for (int number : numbers)
            for (int i = numbers.length-1; i >= 0; i--) {
                System.out.println(i);

            }
        }

    }


