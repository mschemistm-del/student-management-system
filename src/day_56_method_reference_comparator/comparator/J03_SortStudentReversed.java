package day_56_method_reference_comparator.comparator;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class J03_SortStudentReversed {
    public static void main(String[] args) {
        Student student = new Student("A", "G", 23);
        Student student1 = new Student("AY", "Y", 3);
        Student student2 = new Student("BA", "G", 24);
        Student student3 = new Student("AB", "G", 3);
        List<Student> students = new ArrayList<>(Arrays.asList(student, student1, student2, student3));
        System.out.println(students);

                                            //küçükten büyüğe sırala                         //ters çevir
        Comparator<Student> sortByStudentId=Comparator.comparing(Student::getName).reversed();
        students.sort(sortByStudentId);
        System.out.println(students);



    }
}
