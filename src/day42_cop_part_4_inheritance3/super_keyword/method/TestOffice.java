package day42_cop_part_4_inheritance3.super_keyword.method;

public class TestOffice {
    public static void main(String[] args) {
        Person person=new Person();
        Manager manager=new Manager();
        Employee employee=new Employee();
        System.out.println(manager);
        System.out.println(person);
        System.out.println(manager);
    }
}
