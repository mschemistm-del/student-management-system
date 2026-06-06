package day39_oop_part_2.J01;

public class Student {
    private String name;// public olsaydı tüm clas ve pcaketlardan bu alana
    //ulaşılırdı.
    private int age;

    public void setAge(int age){
        if (age<0){
            System.err.println("bu bir yaş olmaz");

        }else {
            System.out.println("age başarı ile yüklendi");
            this.age=age;
        }

    }

    //kurallara göre değer atamadır
    public void setName(String name){

        if(name==null||name=="   "||name.isBlank()){

            System.err.println("geçerli bir isim giriniz");

        }else {
            this.name=name;
            System.out.println(name);

        }
    }

    public String getName() {
        return name;
    }
}
