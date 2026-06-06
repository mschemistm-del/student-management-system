package day_13_Branching_Statement;

public class j01_Break {
    public static void main(String[] args) {


       int aranansayi=5;
        for (int i = 0; i <10 ; i++) {
            System.out.println(i);
            if (i==aranansayi){
                System.out.println("buldun davam etmene gerek yok"); //bu zaten break demek
                break;
            }
        }





    }
}
