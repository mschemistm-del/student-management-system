package day37_passing_object_to_method.J02;

public class StudentObj {
    public static void main(String[] args) {
        Student student=new Student("Ahmet",12);

        changeName(student);



    }

    public static void changeName(Student student) {
        student.name="Mehmet";
        System.out.println(student.name);
    }


}
