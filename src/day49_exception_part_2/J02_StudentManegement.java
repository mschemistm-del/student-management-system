package day49_exception_part_2;

import homeworks.hw01_sms.Student;

import java.util.ArrayList;

public class J02_StudentManegement {
    public static void main(String[] args) {
        Student student1=new Student(1,"a","b",12,'m');
        Student student2=new Student(1,"a","b",12,'m');

        ArrayList<Student> list=new ArrayList<>();
        list.add(student1);
        list.add(student2);
        boolean found=false;
        int studentId=3;
        for (Student each:list){
            if (each.id==studentId){
                found=true;
                break;


            }if (found==false){
                throw new RuntimeException("öğrenci bulunamadı");
            }
        }
        try {
            throw new MyCompileException();
        } catch (MyCompileException e) {
            throw new RuntimeException(e);
        }

    }
}
