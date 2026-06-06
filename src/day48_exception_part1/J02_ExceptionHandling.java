package day48_exception_part1;

import java.util.Scanner;

public class J02_ExceptionHandling {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        try {
            String name = scanner.next();
            name = null;
            System.out.println(name.toLowerCase());
            System.out.println("soyadı girin");
            String lastName = scanner.next();
            System.out.println(lastName.toUpperCase());

        /*
       catch (Exception e){
            //herhangi bir şey olmuş olabili,r sen görmemezlikten gel demek gibi
            System.out.println("kullanıcı ismi null girmiş olabilir");

         */
        } catch (Exception e) {
            System.out.println("Bir hata oluştu: " + e.getMessage());
            /* e.getMessage()
            e.getStackTrace()
            e.printStackTrace();
            sana hatanın "null"dan kaynaklandığını söyler.
             */
        }
    }}







