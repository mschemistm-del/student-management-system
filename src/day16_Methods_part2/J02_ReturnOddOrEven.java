package day16_Methods_part2;

public class J02_ReturnOddOrEven {
    public static void main(String[] args) {
        //verilen sayının tek mi çift mi olduğunu döndür
        /*returnoddoreven 5
        "tek"
        returnoddoreven6
        "çift"
         */

      int num=5;
     String result= returnOddOrEven(num);
        System.out.println(result);
        }
    public static String returnOddOrEven(int num) {
        if (num % 2 == 0) {
            return"odd";

        }else{
            return "even";
        }

            }

    }