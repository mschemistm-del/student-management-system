package day39_oop_part_2.J01;

public class StudentObj {
    public static void main(String[] args) {
        Student student1=new Student();
       // student1.name="!";
        //student1.age=-21;
        //System.out.println("student1.name = " + student1.name);
       student1.setAge(10);
       student1.setName("belma ");
        System.out.println("student1.getClass() = " + student1.getClass());


    }
}
