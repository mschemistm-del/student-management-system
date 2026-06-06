package day45_oob_part6_abstraction;

public interface InterfaceMethods {
    //variables public, static ve final olur
    public static final int VAR=100;
    //public, acces, modifier default
    public void abstractMethod();
    static void staticMethod(){
        System.out.println(VAR);
        System.out.println("Static method");


    }

    //acces modifier ;başında bir şey yoksa default acces modiefier
   public default  void defaultMethod(){
       System.out.println("dfeault method");

    }
    private static void privateMethod(){
        //mesela bir şifre metodu yazdık
        //private classlarınküçük işlerini yapar
        //static olunca objeye gerek olmuyor
        //final baba olamaz, interface alt clasllara baba

    }
}
