package day09_selection_statemenet_nested_if;

public class j02_EligibleToVoteIn_Turkey {
    public static void main(String[] args) {
        //uyruk belirleme

        String citizenship="Turkey";

        //age belirleme

        int age=13;

        //kontrol et ki Türk vatandaşı mı?
         if (citizenship=="Turkey") {

             //kontrol et age 18den büyük ya da eşit mi?
             if (age >= 18) {

                 //print et sen oy kullanabilirsin

                 System.out.println("oy kullanabilirsin");
             }
             //eger 18den küçükse
             else {
                 // yaş dolayısı ile oy kullanamazsın
                 System.out.println("oy kullanmazasın");
                 System.out.println("cause age küçük");
             }
             //eger Türk vatandaşı değilse

         }else {
        //oy kullanmazsın

             System.out.println("oy kullanamazsın");
        //çünkü Türk vatanadaşı değilsin
             System.out.println("çünkü Türk vatandaşı değilsin");

    }




}}
