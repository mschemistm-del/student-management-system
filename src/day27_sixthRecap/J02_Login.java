package day27_sixthRecap;

import java.util.Scanner;

public class J02_Login {
    public static void main(String[] args) {
      String realusername="Mike";
      String realpassword="Abc1";
      Scanner  scanner=new Scanner(System.in);
      int i=0; //i if de de kllanmak için dışarı çıkardık ya da int counter=0; yapıp en sona conuter++ ve allttaki ife de counter yazarız

        for (; i < 3; i++) {
            System.out.println("Enter your username");
            String username=scanner.nextLine();
            System.out.println("Enter your password");
            String password=scanner.nextLine();
            if (username.isBlank()&&password.isBlank()){
                System.out.println("kullanıcı adı ve şifre boş olamaz");
            } else if (username.isBlank()) {
                System.out.println("şifre boş olamaz");

            } else if (password.isBlank()) {
                System.out.println("şifre boş olamaz");
            } else if (!password.equals(realpassword)||!username.equals(realusername)) {
                System.out.println("kullanıcı adı veya şifre yanlış");
            }else {
                System.out.println("başarılı giriş");
                break;
            }
            if (i==3){
                System.out.println("hesabınız kilitlendi");
            }
        }




    }
}
