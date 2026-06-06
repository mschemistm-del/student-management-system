package day20_fifth_recap.pac01;

public class Convertor {
    public double input;
    public double output;

    public void convertMPHtoKM(double mph) {
        input = mph;
        double km = mph * 1.609;
        output = km;

        System.out.println(mph + "MPH=" + km + "KM");


    }

    public void convertKMtoMPH(double km) {
        input = km;
        double mph = km / 1.609;
        output = mph;
        System.out.println(km + "KM=" + mph + "KM");


    }

    public void convertCelciusToFahrenheit(double Celcius) {

        input = Celcius;

        double Fahrenhiet = Celcius * 9 / 5 + 32;
        System.out.println(Celcius + "C=" + Fahrenhiet + "F");

    }

    public void convertFahrenhietToCelcius(double Fahrenhiet) {

        input = Fahrenhiet;
        double Celcius = Fahrenhiet - 32 * 5 / 9;
        output = Celcius;
        System.out.println(Fahrenhiet + "C=" + Celcius + "C");


    }










}
