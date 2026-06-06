package day33_lang_classes;

public class J05_WrapperClassMethods {
    public static void main(String[] args) {
        char ch = '$';
        System.out.println(!Character.isLetterOrDigit(ch));
        String str = "1232dferıuvjdcn&(eERA";

        for (char c : str.toCharArray()) {
            if (Character.isUpperCase(c)) {
                System.out.println(c);

            }


        }
    }}
