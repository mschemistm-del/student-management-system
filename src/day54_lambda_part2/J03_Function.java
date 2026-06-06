package day54_lambda_part2;

import java.util.function.Function;

public class J03_Function {

    public static void main(String[] args) {

        Function<String, Integer> lengthOfString = k -> k.length();
        System.out.println(lengthOfString.apply("sml"));
        Function<Integer, Boolean> isgreater18 = k -> k >= 18;
        System.out.println("isgreater18.apply(23) = " + isgreater18.apply(23));

        Function<String, String> initials = k -> {
            String[] words = k.split(" ");
            return " " + words[0].charAt(0) + words[1].charAt(0);

        };
        System.out.println("initials.apply(\"Berat Erkul\") = " + initials.apply("Berat Erkul"));
    }
}
