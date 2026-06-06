package day21_user_input;

import java.util.Scanner;

public class J01_ScannerInteger {
    public static void main(String[] args) {
        //Scanner kullanmak için önce obje oluştur
        //referans type yaz(referans tipi refeans adı=new refrans tip();


        Scanner scanner1=new Scanner(System.in);
        //byte
        System.out.println("yaşını gir");
       //klavyeden 128 den-127 ekadar sayıları alır
        byte b= scanner1.nextByte();
        System.out.println("yaşınız="+ b);

        System.out.println("**************");
        System.out.println("içinde bulunduğunuz yılı girin");
        short s=scanner1.nextShort();
        System.out.println("bu yıl"+ s);
        int i=scanner1.nextInt();
        System.out.println("Kardeş sayım"+i);
        double d=scanner1.nextDouble();
        System.out.println("maaşınız ne kadar"+d);








    }





}
