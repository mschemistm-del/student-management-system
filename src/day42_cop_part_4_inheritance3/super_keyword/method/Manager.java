package day42_cop_part_4_inheritance3.super_keyword.method;

public class Manager extends Person{

    @Override
    public int hashCode() {
        return super.hashCode();
    }

    @Override
    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    @Override
    public String toString() {
        return super.toString();
    }

    public  void goToOffice(){
        super.goToOffice();
        System.out.println("müdür odasına git");


    }

}
