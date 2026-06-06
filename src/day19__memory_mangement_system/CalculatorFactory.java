package day19__memory_mangement_system;

public class CalculatorFactory {

    public static void main(String[] args) {
     Calculator calculator1=new Calculator();
     int result=calculator1.add(calculator1.clickDigitalButton(3),calculator1.clickDigitalButton(4));
     calculator1.substract(calculator1.clickDigitalButton(3),calculator1.clickDigitalButton(5));
        System.out.println(result);


    }



}
