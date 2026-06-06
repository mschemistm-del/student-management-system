package day43_acces_modifiers_final_keyboard.pac01_acces_modifiers.pac01;

public class ClassA {
    public static int publicVar=100;
    static int defaultVar=100;
    protected static int protectedVar=100;
    private static int privateVar=100;
    private static final double PI=3.14;
    public static void method(){
        System.out.println("publicVar = " + publicVar);
        System.out.println("defaultVar = " + defaultVar);
       System.out.println("protectedVar = " + protectedVar);
        System.out.println("privateVar = " + privateVar);
        //aynı classtan heryer görünür, ulaşılır




    }





}
