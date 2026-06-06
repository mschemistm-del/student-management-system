package day47_oop_part7_polynorphizm.woman;

public class Test {
    public static void main(String[] args) {
       /*
        Wife wife=new Wife();
        wife.role();
        Mother mother=new Mother();
        Mother.role();

        */
//ilk super class(baba), sağ tarafa sub class

        Woman woman=new Wife();
        woman.role();
         woman=new Mother();

        woman.role();
         woman=new Employee();
             woman.role();


    }
}
