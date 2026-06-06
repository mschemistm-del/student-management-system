package day_56_method_reference_comparator.comparator;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class J02_SortStudentList {
    public static void main(String[] args) {
        Student student=new Student("A","G",23);
        Student student1=new Student("AY","Y",3);
        Student student2=new Student("BA","G",24);
        Student student3=new Student("AB","G",3);
        List<Student> students=new ArrayList<>(Arrays.asList(student,student1,student2,student3));
        System.out.println(students);


        //Comparator<Student> sortByName=Comparator.comparing(k->k.getName());
        /*
        "Comparator tipi Student olan bir değişken oluştur,
        Comparator'ın comparing metodunu çağır ve içine Sınıfİsmi::getter koy."
        Kodun anatomisini kafanda şöyle 3 parçaya böl:

Sol Taraf (Ne üretiyorum?): Öğrenci karşılaştırıcı -> Comparator<Student> sortByName

Sağ Taraf (Nasıl yapıyorum?): Karşılaştır... neye göre? -> = Comparator.comparing(...)

Parantez İçi (Kriter ne?): Öğrencinin ismine göre -> Student::getName
         */
        Comparator<Student> sortByName=Comparator.comparing(Student::getName);

        students.sort(sortByName);
        System.out.println("after by sort:"+students);
    }
}
