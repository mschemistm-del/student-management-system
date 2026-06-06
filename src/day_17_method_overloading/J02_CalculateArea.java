package day_17_method_overloading;

public class J02_CalculateArea {
    public static void main(String[] args) {
        //dairenin alanını hesaplayan method
        //diktötgenin alanını hesaplayan method
        //karenin alanını hesaplayan method
        calculateArea(3);
        calculateArea(4,6);
        calcalate(7);
    }

    public static void calculateArea(double radius){
        System.out.println(3.14*radius*radius);


    }
    /*en bilgisi girilir
    uzunluk bilgisi girilir
    dikdörtgenin alanı hesaplanır

     */
    public static void calculateArea(double en, double uzunluk){
        System.out.println(en*uzunluk);

    }
    public static void calcalate(int a){
        System.out.println(a*a);

    }
}
