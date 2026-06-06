package day24_String_part2;

public class JO1_IndexOf {
    public static void main(String[] args) {

        String str="Java Programming";
        //  ilk a nın pozisyonunu ver 01234

        System.out.println("index of first a="+ str.indexOf("a"));
        System.out.println("index of first a="+str.indexOf("a"));
     //programing nerede başlamış
        System.out.println(str.indexOf("Programming"));
        System.out.println(str.indexOf("gr"));
        System.out.println(str.indexOf("a Programmming"));
        int indexOfFirstA=str.indexOf("a");
        int indexOfSecondA=str.indexOf("a",indexOfFirstA+1); //ikinci bulduğu a nın indexi
        System.out.println(str.indexOf("a",indexOfFirstA+1));
        //3. ayı bul
        //indexof aranan harfin ilk konumu verir
        int indexOfThirdA=str.indexOf("a",indexOfSecondA+1);
        System.out.println(str.indexOf("a",indexOfSecondA+1));


    }




}
