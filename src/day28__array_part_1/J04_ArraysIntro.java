package day28__array_part_1;

import java.util.Arrays;

public class J04_ArraysIntro {
    public static void main(String[] args) {
        int [] numbers={32,43,25,56,78};
        //toString; print
        System.out.println("Arrays.toString(numbers)="+ Arrays.toString(numbers));
         //equals=iki arrayi eşit mi diye bakar
        int [] num1={1,2,3};
        int []num2 ={1,3,2};
        System.out.println("Arrays.equals(num1,num2)="+Arrays.equals(num1,num2));
//ikisini debüyükten küçüğe sırala ve bak eşit mi ?
        Arrays.sort(num1);
        Arrays.sort(num2);
        System.out.println("Arrays.equals(num1,num2) after sort ="+Arrays.equals(num1,num2));

        int[] numbers1={1,3,56,77};
        Arrays.sort(numbers1);
        Arrays.binarySearch(numbers1,56); //binary için aradığımız dizi düzenli olmalı
        System.out.println("binarySearch="+Arrays.binarySearch(numbers1,56));

        String []letters={"A","B","C","Z","K"};
        Arrays.sort(letters);
        System.out.println("sort sonrası dizilim="+ Arrays.toString(letters));

        //coppy
        String [] copyOfOrginal=Arrays.copyOf(letters,4);
        System.out.println("Arrays.toString(copyOfOrginal)="+Arrays.toString(letters));



    }
}
