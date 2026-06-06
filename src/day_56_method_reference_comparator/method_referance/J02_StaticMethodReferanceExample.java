package day_56_method_reference_comparator.method_referance;

import java.util.function.Function;

public class J02_StaticMethodReferanceExample {




    public static int square(int a){

        return a*a;
    }
    public static void main(String[] args) {
        Function<Integer,Integer> squareWithLambda=k->J02_StaticMethodReferanceExample.square(k);

        System.out.println("squareWithLambda.apply(5) = " + squareWithLambda.apply(5));

        Function<Integer,Integer> squareWithMethodLambda= J02_StaticMethodReferanceExample::square;
        System.out.println("squareWithMethodLambda.apply(10) = " + squareWithMethodLambda.apply(10));


    }
}
