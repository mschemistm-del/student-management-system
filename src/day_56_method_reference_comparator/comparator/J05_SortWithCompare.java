package day_56_method_reference_comparator.comparator;

public class J05_SortWithCompare {
    public static void main(String[] args) {
        Student student1=new Student(("ARIF"),"GUN",20);
        Student student2=new Student(("SAMI"),"GUNLUK",22);

        String str1="sami";
        String str2="arif";

        System.out.println(str1.compareTo(str2));
        if (str1.compareTo(str2)>0){
            System.out.println(str1 +" "+ "alfabede daha sonra gelir");

        }else {
            System.out.println(str1+" alfabede daha önce gelir");
        }
        //  Karşılaştırma sonucunu > 0 ile kontrol ediyoruz
        if (student1.getName().toUpperCase().compareTo(student2.getName().toUpperCase()) > 0) {
            // student1'in ismi alfabetik olarak student2'den sonra geliyorsa
            System.out.println(student1.getName() + " alfabede " + student2.getName() + " kullanıcısından sonra gelir.");
        } else {
            System.out.println(student2.getName() + " alfabede " + student1.getName() + " kullanıcısından sonra gelir veya eşittir.");

        }
    }
}
