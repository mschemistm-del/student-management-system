package day54_lambda_part2;

import java.util.function.Predicate;

public class J01_Predicate {
    public static void main(String[] args) {
    //predicate;yüklem_
        Predicate<String >isLongerThan6=k->k.length()>6;
        System.out.println(isLongerThan6.test("adam"));
        Predicate<String>emailcheck=k->k.contains("@");
        System.out.println(emailcheck.test("mnvvvr@com"));
        Predicate<Integer>isEven=k->k%2==0;
        System.out.println(isEven.test(4));








    }
}
