package onmyown_tasks;

import java.util.Arrays;

public class J08_DiscountProduct {

    /*Write a java program to find the expensive product after the applying a discount.
    The rules: you get a 25 % discount only on the second product in the array.Finally,
    display the updated prices and identify which product is the most expensive
     */
    static String[] product={"scarf", "slipper", "trouser", "skirt", "sweaters"};
    static double[] fees={12.0,23.4,50.0,10.0,30.0};

    public static void main(String[] args) {
        findMoreExpensive();
        DisplayUptades();
        Applyingdiscount();


    }
    private static void Applyingdiscount() {
        fees[1]=fees[1]*0.75;
    }

    private static void DisplayUptades() {
        System.out.println(".....Fees are after discount.....");
        for (int i = 0; i < product.length; i++) {
            System.out.println(product[i]+ ":"+fees[i]+"$");

        }
    }


    private static void findMoreExpensive() {
        double maxPrice = fees[0];
        int maxIndex = 0;
        for (int i = 0; i < fees.length; i++) {
            if (fees[i]>maxPrice){
                maxPrice=fees[i];
                maxIndex=i;
            }
        }
        System.out.println("most expensive="+maxPrice+"$");
    }
    }
