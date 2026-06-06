package homeworks.hw01_sms;

import java.util.ArrayList;

public class StudentManagement {
     ArrayList<Student> students;
     //obje oluşmadı new yapmadık ya,no argumantal yapalım

    public StudentManagement() {
        students=new ArrayList<>();//non argumant genrate gir cons boş ok de
        /*
        Default Constructor" ile Farkı Nedir?
Burada çok önemli bir kural var:Sen hiçbir constructor yazmazsan:
Java arka planda gizli ve içi boş bir "Default Constructor" oluşturur.
Sen kendi No-Arg Constructor'ını yazarsan: Artık ipler senin elindedir.

Nesne oluşturulduğu an yapılacak özel işleri
(senin örneğinde ArrayList'i new yapmak gibi) buraya yazarsın.
         */

    }
    public void addStudent(Student student){

        this.students.add(student);
    }
    public void addAllStudent(ArrayList<Student> listOfStudent){
        this.students.addAll(listOfStudent);
    }

    public void deleteStudentWithId(int studentId){
        for (Student student : this.students) {
            if (student.id==studentId){
                this.students.remove(student);
                System.out.println("studentId şu olan silindi = " + studentId);
                break;
            }

        }

    }
    public ArrayList<Student> searchStudentWithName(String firstname){
        ArrayList<Student> result=new ArrayList<>();
        for (Student student : this.students){
            if (student.firstname.equalsIgnoreCase(firstname)){
          result.add(student);

            }
        }
        return result;




    }

    public Student getStudentWithId(int studentId){
        for (Student student : this.students) {
            if (student.id==studentId){

                System.out.println("studentId şu olan listede bulundu = " + studentId);

                return student;

            }

        }
        System.out.println("studentId şu olan listede bulunmadı = " + studentId);
        return null;
    }

}
