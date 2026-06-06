package day47_oop_part7_polynorphizm.scope;

public class Test {
    public static void main(String[] args) {
        Parent parent=new Child();//SOLDAKİ PARENT NELERİN ACCESİBL OLDUĞUNU GÖZTERİR
        //SAĞ TARAF  SUB CLASS NEYİN YAPILACAĞINa
        parent.p1();
        Parent parent1=new Child2();//SOLDAKİ PARENT NELERİN ACCESİBL OLDUĞUNU GÖZTERİR
        //SAĞ TARAF  SUB CLASS NEYİN YAPILACAĞINa
        parent.p2();
        parent1.p2();
        parent1.p1();
        //scope o anki talimatı gösterir, yani sub class
        ((Child)parent).c1();  //referans type casting yani ababya sen çocuk ol demek,
        // inte long gibi davran der gibi
        double a=5;
        int b=(int) a;
        ((Child)parent1).c1();

    }
}
