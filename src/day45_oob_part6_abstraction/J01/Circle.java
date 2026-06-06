package day45_oob_part6_abstraction.J01;

public class Circle extends Shape {
    public double radius;
    public Circle() {
        this.radius = radius;
    }

    @Override
    public double area() {

        //pi*r2
        return Math.PI*radius*radius;
        //final olduğu için büyük(arka planda public static double PI=14 VAR)
    }
}
