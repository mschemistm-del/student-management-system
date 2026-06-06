package day26_string_example;

import java.util.Scanner;

public class J01_TotalNumberOfLetters {
    public static void main(String[] args) {
      //Kulllanıcının adını ve sayadını veren bir program yazın

      //dışarıdan bilgi almalıyım
        Scanner scanner=new Scanner(System.in);

      //Aldığım ad için bir veribale tanımlamam lazım
        System.out.println("Adınızı Giriniz");
        String name=scanner.nextLine();

      //Aldığım soyadı için veriable tanımlamam lazım
        System.out.println("Sayadını giriniz");
        String lastname=scanner.next();

      //aldığım ad değerindeki harf sayısını veren bir yol lazım
        int lenghtOfName=name.length();

      //aldığım  soyad değerindeki harf sayısını veren bir yol lazım
        int lenghtOflastname=lastname.length();
        name=name.replace(" ","");

        //sonda bunların toplamını print ettirmem lazım
        System.out.println("Adınız ve soyadınızdaki toplam karakter sayısı="+(lenghtOfName+lenghtOflastname));


     scanner.close(); //oluşan objenin hafızadan silinmesini sağlar.işiniz bitince silmeye yarar




    }






}
