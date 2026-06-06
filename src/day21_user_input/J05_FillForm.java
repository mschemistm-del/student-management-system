package day21_user_input;

import java.util.Scanner;

public class J05_FillForm {
    public static void main(String[] args) {
        //adınızı girin
        //soyadınızı girin
        //yaşınızı girin
        //adres girin

        Scanner scanner=new Scanner(System.in);
        System.out.println("Adınızı giriniz");

        String ad=scanner.nextLine();
        System.out.println("Soy Adınızı giriniz");
        String soyadı=scanner.nextLine();

        scanner.nextLine(); //next line metodunda öncesinde yoksa bir tane eklenir
        System.out.println("yaşınızı giriniz");
        int age=scanner.nextInt();
        System.out.println("adresinizi giriniz");
        String adres=scanner.nextLine();
        System.out.println("AD:"+ad);
        System.out.println("SOYAD:"+soyadı);
        System.out.println("Yaşınız:"+age);
        System.out.println("Adres:"+adres);








    }








}
