package day08_selection_ifElse;

public class j08_sumdigits {
    public static void main(String[] args) {
        int num1=65;
        //son haneyi almak için oana bölmğünen kalanı alabliirsin
        int sonDigit=num1%10;
        System.out.println(sonDigit);
        //onlar basamağındaki sayıyı almak için 10a bölüm bize bu digiti verir
        int ikincidigit=num1/10;
        System.out.println(ikincidigit);
        System.out.println(sonDigit + ikincidigit);


        int num2=456;
        //son basamağı %10
        int sonbasamak=num2%10;
        int ilkBasamak=num2%100;
        System.out.println(sonbasamak);
        System.out.println(ilkBasamak);
        System.out.println(num2/10%10);



    }



}
