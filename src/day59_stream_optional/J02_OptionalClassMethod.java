package day59_stream_optional;

import java.util.Optional;

public class J02_OptionalClassMethod {
    public static void main(String[] args) {


        String a = "mnvvr";
        Optional<String> opt = Optional.of("slm");
        System.out.println(opt.get());
        System.out.println(opt.isPresent());
        System.out.println("opt.isEmpty() = " + opt.isEmpty());
        opt.ifPresent(k -> System.out.println("if present" + k));
        Optional<String> opt2 = Optional.of("mnvvr");
        System.out.println(opt2.isEmpty());
        opt2.ifPresent(k -> System.out.println(k.substring(0)));
        opt2.orElseThrow(()->new IllegalArgumentException("value not found"));




    }
}
