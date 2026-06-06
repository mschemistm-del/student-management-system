package day15_Mathods_Part1;

public class J04_MethodsWithParameter {
    public static void main(String[] args) {
       //create a method for saying 8 odd or even

       isEightOddOrEven();

    }
    public static void isEightOddOrEven(){
        if (8%2==0){
            System.out.println("8bir çift sayıdır");
        }


    }
public static void isEvenOrOdd(int number){
    int Number=8;
    if (number%2==0){
        System.out.println( Number+"birçift sayıdır");

    }  else {
        System.out.println(Number +"tek sayıdır");
    }


}

}
