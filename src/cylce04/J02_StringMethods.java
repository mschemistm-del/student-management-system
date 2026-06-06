package cylce04;

public class J02_StringMethods {
    public static void main(String[] args) {
        String s1="abc";
        String s2="abc";
        if (s1==s2){
        System.out.println("same adres");


    } else{
            System.out.println("different adress");
        }
        String s3=new String("abc");
        String s4=new String("abc");
        if (s3==s4){
            System.out.println("same adres");


        } else{
            System.out.println("different adress");
        }
        System.out.println(s3.equals(s4));

}


}
