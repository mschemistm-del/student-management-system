package day10__selection_statements_switch_ternary;

public class j03_convertDigitToLetter {
    public static void main(String[] args) {
        /*
        1_>bir
        2->iki
         */
        //int num=234;
       // String result1="İki Yüz";
        int number=4;
        String result="";

        switch (number) {
            case 1:
                result = "Bir";
                break;
            case 2:
                result = "ıki";
                break;
            case 3:
                result = "üç";
                break;
            case 4:
                result = "dört";
                break;
            default:
                result = "tanımsız";
        }
        if (result=="iki"){
                System.out.println("İki Yüz");
        }else{

                System.out.println(result + "yüz");
            }






    }
}
