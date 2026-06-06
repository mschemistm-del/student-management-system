package day_17_method_overloading;

public class J04_Calculator {
    public static void main(String[] args) {
        String result= calculate(15,6,'*');

        System.out.println(result);
    }



    public static String calculate(int num1,int num2, char operator) {
        switch (operator) {
            case '+':
              return "sonuc:"+(num1+num2);
            case '-':
                return "sonuc:"+(num1-num2);
            case '*':
                return "sonuc:"+(num1*num2);
            case '/':
                if (num2==0){
                    return "hata:bölme yapılamaz";

                }else{
                    return "sonuc:"+(num1/num2);
                }
            case '%':
            default:
                return "sonuc: geçersiz operator";
        }

    }
}
