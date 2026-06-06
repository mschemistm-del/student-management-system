package day_14_fourthWeek_Recap;


public class JP01_Stars {
    public static void main(String[] args) {
 /*
        System.out.print("*  ");
        System.out.print("*  ");
        System.out.print("*  ");
        System.out.print("*  ");
        System.out.print("*  ");
        System.out.print("*  ");

  */
        int starNumber = 6;
        for (int i = 0; i < starNumber; i++) {
            System.out.print("*  ");


        }
        System.out.println();
        for (int i = 0; i < starNumber; i++) {
            System.out.print("*  ");

        }
        System.out.println();
        for (int i = 0; i < starNumber; i++) {
            System.out.print("*  ");

        }
        System.out.println();
        for (int j = 0; j < starNumber; j++) {  //bu da tekrar edilen satırlar
            System.out.println();
            for (int i = 0; i < starNumber; i++) { //bu tek satır
                System.out.print("*  ");


            }
        }


    }

}
