package day43_acces_modifiers_final_keyboard.pac01_acces_modifiers.pac01;

public class ClassB {
    public static void main(String[] args) {
        System.out.println(ClassA.protectedVar);
        System.out.println(ClassA.publicVar);
        System.out.println(ClassA.defaultVar);
       // System.out.println(ClassA.privateVar);  aynı packet de private ulaşılamaz
    }
}
