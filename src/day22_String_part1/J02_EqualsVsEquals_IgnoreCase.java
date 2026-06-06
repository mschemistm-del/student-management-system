package day22_String_part1;

public class J02_EqualsVsEquals_IgnoreCase {

    public static void main(String[] args) {


        //sınııfmızdaki Arifi söyle
        String str1 = "Arif Gun";
        //sınıfımızdaki arifi söyle .Her iki Arifi faarklı algılar
        String str2 = "arif Gun";
        System.out.println(str1==str2);
        System.out.println(str1.equals(str2));
        System.out.println(str1.equalsIgnoreCase(str2));

        String str4="gün";
        String str5="gun";
        System.out.println(str4.equalsIgnoreCase(str5));









    }

}
