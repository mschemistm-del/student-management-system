package day36__cop_art_1_constructor.J04;

public class CarObject {
    public static void main(String[] args) {


        Car car=new Car();
        System.out.println(car.fuelLevel);
        Car car2=new Car("auidi");
        System.out.println( (car2.fuelLevel));
        // cons overloading parametrelerin farklı olması
    }
}
