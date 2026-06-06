package day_56_method_reference_comparator.method_referance;

import java.util.function.Supplier;

public class J01_InstanceMethodReferenceExample {
    public static void main(String[] args) {
String message="hello world";
                            //lambda expression ile yapımı;
        Supplier <String> withLambda=()->message.toUpperCase();
        System.out.println("withLambda.get() = " + withLambda.get());
        String name="mnvvr";
        Supplier<String> withMethodReferans=name::toUpperCase;
        System.out.println("withMethodReferans.get() = " + withMethodReferans.get());


    }
}
