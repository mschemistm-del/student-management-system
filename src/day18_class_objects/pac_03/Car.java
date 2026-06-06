package day18_class_objects.pac_03;

public class Car {
    public String make;
    public String model;
    public int year;
    public String color;
    public double yakitMiktarı;
    public void start(){

        System.out.println("araba çalışıyor");

    }
    public void stop(){
        System.out.println("araba durdu");
    }

    @Override
    public String toString() {
        return "Car{" +
                "make='" + make + '\'' +
                ", model='" + model + '\'' +
                ", year=" + year +
                ", color='" + color + '\'' +
                ", yakitMiktarı=" + yakitMiktarı +
                '}';
    }

    // CarObject diye class oluştuurp bu tempalti kullanarak
    //çeşitli arbalar oluşturup ekrana özelliklerin yazdır

}
