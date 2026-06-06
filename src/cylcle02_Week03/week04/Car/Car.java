package cylcle02_Week03.week04.Car;

public class Car {

    String model;
    double tank;
    int year;
    public void start(){
        System.out.println(this.model +"is working");
    }

    @Override
    public String toString() {
        return "Car{" +
                "model='" + model + '\'' +
                ", tank=" + tank +
                ", year=" + year +
                '}';
    }
}

