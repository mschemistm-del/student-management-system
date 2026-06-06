package cylce04.week01;

public class J05_IfElseIf {
    public static void main(String[] args) {
       int grade=70;
       if (grade>=85){
           System.out.println("AA");
       } else if (grade>=80) {
           System.out.println("AB");

       } else if (grade>=75) {
           System.out.println("BB");

       }else {
           System.out.println("BC");//KONTROL YUKARIDAN AŞAĞI İLK DOĞRUDA DURUR
           //if else aslında boolean döner
       }


    }
}
