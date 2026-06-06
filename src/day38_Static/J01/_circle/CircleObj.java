package day38_Static.J01._circle;

import day38_Static.J01.Circle;

public class CircleObj {
    public static void main(String[] args) {

        Circle circle1=new Circle(5);
        Circle.pi=3;
        System.out.println(circle1.radius);
        System.out.println(circle1.pi);
        Circle circle2=new Circle(4);
        //STATİCLER CLASS İSMİYLE ÇAĞRILIR



    }
}
