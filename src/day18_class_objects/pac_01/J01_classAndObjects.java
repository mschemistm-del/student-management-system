package day18_class_objects.pac_01;

import day18_class_objects.pac_01.Student;

public class J01_classAndObjects {

    public static void main(String[] args) {
        String firstName="Sami";
        String lastName="Mutlu";
        int age=23;
        char gender='M';


        Student Sami=new Student();
        Sami.firstName="Sami";
        Sami.lastName="Mutlu";
        Sami.age=23;
        Sami.gender='M';
        Sami.study();


        System.out.print(Sami);

        Student Arif=new Student();
        Arif.firstName="Arif";
        Arif.lastName="Gun";
        Arif.age=21;
        Arif.gender='M';
        System.out.println(Arif);
        Arif.study();
        System.out.println(Student.courseName());



    }








}
