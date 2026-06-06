package day54_lambda_part2;

public class CalculatorTest {
    public static void main(String[] args) {
       Calculator<Integer,Integer,Integer>  add=(k,l)->(k+l);

        System.out.println("add.calculate(4,5) = " + add.calculate(4, 5));
        Calculator<Integer,Integer,Integer>  subs=(k,l)->(k-l);
        System.out.println("subs.calculate(34,56) = " + subs.calculate(34, 56));
        String input="brrn";
        if (input instanceof String)
            System.out.println("hatali veri");


    }
}
