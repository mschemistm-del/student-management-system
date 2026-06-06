package day37_passing_object_to_method.J01;

public class AppleClient {
    public static void main(String[] args) {
      Apple apple=new Apple();
      Apple apple1=new Apple();
      apple1.color=apple.color;
        System.out.println(apple.color);
        int a=5;
        changeA(a);
        System.out.println(a);

       // objenin refransını
        ChangeColor(apple);



    }

    public static void changeA(int a) {
    }

    public static void ChangeColor(Apple obj
    ) {

        obj.color="white";



    }


}
