package day36__cop_art_1_constructor.J04;

public class Car {
    String make;
    String model;
    double fuelLevel;
    {
        this.fuelLevel=100;  // cons önce çalışır ve her obje ile  çalışır
                             //yani her arabada full yakıt olacak
                               //initializer block
        System.out.println("init block");
    }


    public  Car(String make){
        this.make=make;



    }
    public  Car(){
        System.out.println("cons non arg");



    }




}
