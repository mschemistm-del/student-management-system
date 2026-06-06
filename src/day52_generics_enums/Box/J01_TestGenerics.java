package day52_generics_enums.Box;

import day52_generics_enums.Box.Box;

public class J01_TestGenerics {
    public static void main(String[] args) {
        String a="123";
        Integer b=123;
        Box<Integer> integerBox=new Box<>(1223);
        Box<String> stringBox=new Box<>("123334");
        Box<Double> doubleBox=new Box<>(876.99);
        System.out.println("doubleBox.getItem() = " + doubleBox.getItem());









}
}