package day59_stream_optional;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class J03_OptionalStudentDataBase {



    static class Student{
        String name;
        int age;

        public Student(String name, int age) {
            this.name = name;
            this.age = age;
        }

        @Override
        public String toString() {
            final StringBuilder sb = new StringBuilder("Student{");
            sb.append("name='").append(name).append('\'');
            sb.append(", age=").append(age);
            sb.append('}');
            return sb.toString();
        }



        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public int getAge() {
            return age;
        }

        public void setAge(int age) {
            this.age = age;
        }
    }
    public static void main(String[] args) {
       //
      Student student=new Student("ayse",23);
      Student student2=new Student("bhr",23);
      Student student3=new Student("ase",21);
      Student student4=new Student("mrym",25);
        List<Student>students= Arrays.asList(student,student2,student4,student3,new Student("ayse",23));
        String aranan="ayse";
        Optional <Student>optionalStudent=students.stream()
                .filter(st->st.getName().equals(aranan))
                .findFirst();
        System.out.println(optionalStudent.isEmpty());
        String result= optionalStudent.map(k->"Bulunan Öğrenci:"+ k.getName()+"yaşı:"+k.getAge())
        .orElse("böyle bir öğrenci yok");

        System.out.println(result);
        System.out.println("******************************");
        String aranan1="ays";
        Optional <Student>optionalStudent1=students.stream()
                .filter(st->st.getName().equals(aranan1))
                .findFirst();
        System.out.println(optionalStudent1.isEmpty());
        String result1= optionalStudent1.map(k->"Bulunan Student:"+ k.getName() +" , "+ "age:"+k.getAge())
                .orElse("böyle bir student yok");

        System.out.println(result1);

    }
}
