package day44_oob_oart5_abstraction.J04;

public class Employee extends Assistant{
    @Override
    public void enterTime() {
        super.enterTime();
        System.out.println("Geç kalanlar tutanak tutulacaktır.");
    }

    @Override
    public String toString() {
        return "Employee{} " + super.toString();
    }

    @Override
    public void DoNotSmoke() {

    }
}

