package homeworks.hw01_sms;

import java.util.ArrayList;

public class StudentManagmentTest {
    public static void main(String[] args) {
        StudentManagement sms=new StudentManagement();
       
       Student student1=new Student(1,"ayşe","toprak",12,'f');
       Student student2=new Student(5,"ayş","toprak",12,'f');
       Student student3=new Student(5,"aye","toprak",12,'f');
       Student student4=new Student(51,"aşe","toprk",12,'m');
        ArrayList<Student>list=new ArrayList<>();
        list.add(student1);
        list.add(student2);
        list.add(student3);
        list.add(student4);
        sms.addAllStudent(list);
        System.out.println("list = " + list);
        
    }
    
}
