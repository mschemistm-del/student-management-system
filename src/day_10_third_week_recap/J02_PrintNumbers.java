package day_10_third_week_recap;

public class J02_PrintNumbers {
    public static void main(String[] args) {
      /*
      123
      yüzyirmiüç
       */
     int number=123;
     int birler=number%10;
     int yüzler=number/100;
     int onlar=number/10%10;

     switch (yüzler){
         case 1:
             System.out.print("yuz");
             break;
         case 2:
             System.out.print("iki yüz");
             break;

     }
     switch (onlar){
         case 1:
             System.out.print("on");
             break;
         case 2:
             System.out.print("yirmi");
             break;
         case 3:
             System.out.print("otuz");
             break;
     }
     switch (birler){
         case 1:
             System.out.print("bir");
             break;
         case 2:
             System.out.print("iki");
             break;
         case 3:
             System.out.print("uc");
             break;
     }







    }





}
