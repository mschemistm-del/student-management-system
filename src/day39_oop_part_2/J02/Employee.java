package day39_oop_part_2.J02;

public class Employee {


        private String FirstName;
        private int age;

    public Employee(String firstName, int age) {
        FirstName = firstName;
        this.age = age;
    }

    public Employee() {

    }

    public void setFirstName(String firstName) {
        FirstName = firstName;
        if (FirstName.isBlank()||FirstName.isEmpty()||FirstName.contains("1"))
            System.out.println("hatalı = " + FirstName);
    }
    public void setAge(int age){
        if (age<18){
            System.out.println("hatalı = " + age);
            System.exit(1);//DURDUR DEMEK
            //System.exit(0);//DURDUR VE HATAYI SÖYLE DEMEK
            this.age=3;
            this.FirstName="invalid";
            System.exit(1);
        }

    }




    public int getAge() {
        return age;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "FirstName='" + FirstName + '\'' +
                ", age=" + age +
                '}';
    }
}


