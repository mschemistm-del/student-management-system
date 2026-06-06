package day36__cop_art_1_constructor.J01;

public class ConstructorIntro {
    String name;  // null
    int age;      //o
    /*
    public constructor dfeault
     */

    public ConstructorIntro(String name,int age){
        this.name=name;
        this.age=age;
        System.out.println("paramatizied cons called");


    }
    public static void main(String[] args) {
        ConstructorIntro obj3=new ConstructorIntro("Ahmet",20);
        System.out.println(obj3.name+ " " +obj3.age);
        System.out.println(obj3.name);
        System.out.println(obj3.age);
        //constraructor objeyi kaydeder







    }
}
