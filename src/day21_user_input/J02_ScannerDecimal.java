package day21_user_input;

import java.util.Scanner;

public class J02_ScannerDecimal {
    public static void main(String[] args) {
      //kullanıcıdan iki sayı al ve ekrana yazdır
        Scanner scanner=new Scanner(System.in);
        System.out.println("Birinci numarayı girin");

        double number=scanner.nextDouble();
        System.out.println("ikinci numarayı gir");
        float number2=scanner.nextFloat();
        System.out.println("girdiğiniz değerlerin toplamı="+(number+(double)number2));

     //ikisi de aynı variable olsun yani ikisi de double olsun veri kaybı olmamamsı için






    }



}
