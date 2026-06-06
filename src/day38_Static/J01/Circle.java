package day38_Static.J01;

public class Circle {
    //instance veriable=kendine özel özellikler
    public double radius;
    //static olunca bütün herkes için aynı oluyor.
    public   static double pi=3.14;
   // public  final static double pi=3.14; final yapınca değiştirilemez


    @Override
    public String toString() {
        return "circle{" +
                "radius=" + radius +
                '}';
    }

    public Circle(double radius) {
        this.radius = radius;


    }
}
