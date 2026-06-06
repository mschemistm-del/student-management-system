package day45_oob_part6_abstraction.J01;

import java.util.ArrayList;

public class Test {
    public static void main(String[] args) {

        Circle circle1= new Circle();
        Circle circle2= new Circle();
        Circle circle3= new Circle();
        Cylinder cylinder1= new Cylinder();
        Cylinder cylinder2= new Cylinder();
        Cylinder cylinder3= new Cylinder();
        ArrayList<Shape> list=new ArrayList<>();//bir referans birden fazla objeyi karşılayıp
        //birden fazla action yapabilir.
        list.add(circle3);
        list.add(circle2);
        list.add(circle1);
        list.add(cylinder1);
        list.add(cylinder2);
        list.add(cylinder3);
    }
}
