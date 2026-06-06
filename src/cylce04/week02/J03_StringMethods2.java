package cylce04.week02;

import java.util.Arrays;
import java.util.Locale;

public class J03_StringMethods2 {
    public static void main(String[] args) {
         String s1="     Adam   ";
        System.out.println(s1);
        System.out.println(s1.trim());
        System.out.println(s1);
        //string classı immutable dır yani orjinali bozmadan trim yapıp bırakır
        System.out.println(s1.charAt(6));
        System.out.println(s1.length());
        String s3="SELAMiSMiKUŞATSINHEPiMiZi";
        System.out.println(s3.substring(5,8));
        char[] charARRAY=s3.toCharArray();
        String[]ds =s3.split("S");
        System.out.println(Arrays.toString(ds));
        String email="sml@cydeo.com";
        String[] split =email.split("@");
        System.out.println(Arrays.toString(split));
        System.out.println(s3.toLowerCase(Locale.forLanguageTag(s1)));

    }
}
