package onmyown_tasks;

import java.util.Arrays;

public class J02_MultiDimensionalArray {
    //dizi içinde dizi
    public static void main(String[] args) {
       String [] scienceTeachers={"sml","mnvvr"};
       String [] mathTeachers={"ali","bahar"};
       String[] [] allTeachers={scienceTeachers,mathTeachers};
       //iki boyutlu bir matris yapalım
       int [] [] numbers={
               {1,2,3}, //index=0
               {4,5,6},//index=1
               {7,8,9}, // index=2
       };
        System.out.println("numbers[1][2] = " + numbers[1][2]);
        System.out.println("numbers[2][2] = " + numbers[2][2]);

        System.out.println("Arrays.toString(numbers) = " + Arrays.toString(numbers));
        System.out.println("Arrays.toString(numbers[0]) = " + Arrays.toString(numbers[0]));
        System.out.println("Arrays.deepToString(numbers) = " + Arrays.deepToString(numbers));


    }
}
