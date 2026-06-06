package day_17_method_overloading;

public class J01_MethodsOverLoadingIntro {
    public static void main(String[] args){

        //bir metot lazım hangi numara tipini verirsem vereyim onu ekrana yazıdrsın
        display(5);
        display(10.0);
        display('c');


        display("ayse");
        sum(2,3);
        sum(2,3,4);
        sum(3,5.4);


    }
public static void sum(int num1, double num2){
    System.out.println(num1+num2);


}
public static void sum(int num1, int num2,int num3){
    System.out.println(num1+num2+num3);
}
public static void sum(int num1, int num2){
    System.out.println("five method");
    System.out.println(num1+num2);
}

public static void display(int number){
    System.out.println("fist method");
        System.out.println(number);

    }
public static void display(double number){
    System.out.println("second method");
    System.out.println(number);
}
public static void display(String value){
    System.out.println("third method");
    System.out.println("value");
}

public static void display(char c){
    System.out.println("fourth method");
    System.out.println(c);

}
}
