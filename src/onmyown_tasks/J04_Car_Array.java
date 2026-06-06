package onmyown_tasks;

import java.util.Scanner;

public class J04_Car_Array {
    /*create an array that holds cars(honda , toyota, murat, bmw) and another array prices. Ask the user
    to enter an index number to choose his/her dream car. And print the price of the cars price as shown on
    the table. If the input is not between 0 and 6, prinnt invalid input.
     */
    public static void main(String[] args) {
        String[] cars = {"honda", "toyota", "murat", "bmw"};
        int[] price = {2000, 1500, 6000, 12000};
        Scanner input = new Scanner(System.in);
        System.out.println("chose a number for dreams car=(0-3)");
        int seçim = input.nextInt();
        if (seçim >= 0 && seçim < cars.length) {
            System.out.println("seçtiğiniz araba=" + cars[seçim]);
            System.out.println("Fiyatı=" + price[seçim]);

        } else {
            System.out.println ("lütfen 0 ile " + (cars.length - 1) + "aralığında seçim yapınız");
        }
    }












    }

