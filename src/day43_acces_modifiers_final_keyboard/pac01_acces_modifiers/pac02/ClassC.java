package day43_acces_modifiers_final_keyboard.pac01_acces_modifiers.pac02;

import day43_acces_modifiers_final_keyboard.pac01_acces_modifiers.pac01.ClassA;

public class ClassC extends ClassA {
    public static void main(String[] args) {
        System.out.println(ClassA.publicVar);
        System.out.println("ClassA.protectedVar = " + ClassA.protectedVar); //extends yazınca ulaşabildik


    }
}
