package day16_Methods_part2;

public class J03_ReturnNumbersAsWord {
    public static void main(String[] args) {
        //bir metot yazalım sayıları kelimeye çevirsin
        //   convertNumberToWord
    String result=convertNumberToWord(5);
        System.out.println(result);
    String result1= convertNumberToWord1(3);
        System.out.println(result1);
    }
    public static String convertNumberToWord(int number) {
        if (number==5){
            return "five";
        } else if (number==4) {
            return "four";
        } else if (number==3) {
            return "tree";

        } else if (number==2) {
            return "two";

        }else{
            return "hatalı";

        }


        }
    public static String convertNumberToWord1(int number) {
        switch (number) {
            case 1:
                return "bir";
            case 2:
                return "iki";
            case 3:
                return "uc";
            default:
                return "hatalı";


        }

    }

    }


