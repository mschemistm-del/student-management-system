package day36__cop_art_1_constructor.J03;

public class CarObjects {

    public static void main(String[] args) {
        //BİR ARABA YAPALIM
        Car car=new Car("T5","TOGG", 2000,"MAVİ",false);



        // BİR ELEKTRİKLİ ARABA YAPALIM
        Car car2=new Car(false);



        //markası TOGG olan 10x elektrikli araba yaacağız

        Car car3=new Car("toyoto","t5",2300,"mavi",false);
      car3.color="white";

        System.out.println(car3.make + " " + car3.model + " " + car3.color);
//cons overloading




        Car car4=new Car();
        System.out.println(car4);
    }


}
