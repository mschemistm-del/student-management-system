package day22_String_part1;

public class J02_Equals_MethodsEqualsSign {

    public static void main(String[] args) {


//literal burada data String poolda oluşuyor
        String str1="Sami";
        String str2="Sami";

        System.out.println(str1==str2);
// ama new dediğinde yeni bir hafızada yer açılıyor bunu yeni algılor. ama sırayla okutabilirsin
        String str3=new String("Sami");
        System.out.println(str1==str3);
        System.out.println(str1==str2);
        System.out.println(str1.equals(str3));// equals metodu dğerlei kontrol etmyeye yarar.Direkt değere bakar.

    }
}
