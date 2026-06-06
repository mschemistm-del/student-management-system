package day_17_method_overloading;

public class JO5_Factaorial {
    public static void main(String[] args) {
      int result= factorial (5) ;

        System.out.println(result);

    }
    public static int factorial (int num){
        int result=1;
        if (num == 0 || num==1) {
            return 1;

        }else {
            for (int i = 1; i <=5; i++) {
                result=result*i;

            }
        }

    return result;



    }









}
