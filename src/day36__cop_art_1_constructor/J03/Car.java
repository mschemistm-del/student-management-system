package day36__cop_art_1_constructor.J03;

public class Car {


    String make;
    String model;
    double price;
    String color;

    boolean isFuel;
    public Car(String make, String model, double price, String color, boolean isFuel) {
        this.make = make;
        this.model = model;
        this.price = price;
        this.color = color;
        this.isFuel = isFuel;
    }
    public Car(String make, String model, double price) { // constructorlar özelleşmiş metotlardır
        // bir de class ismi ile aynı olmalı

        this(make, model, price, "Bilinmiyor", true);
    }


    public Car (boolean isFuel){
        this("Markasız", "Modelsiz", 0.0, "Renksiz", isFuel);


   }

public Car(){}

    public String toString() {
        return "Car{" +
                "make='" + make + '\'' +
                ", model='" + model + '\'' +
                ", price=" + price +
                ", color='" + color + '\'' +
                ", isFuel=" + isFuel +
                '}';
    }

}

