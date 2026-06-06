package cylce04.week02;

public class Calculator_task {
    /*
    bir metot yaz 3 parametreli
    1. 1.sayının kendisi(double)
    2.2. sayı(double)
    3. operator(+,-,*,/) işlemleri yapan bir metot yaz
    switch case ile
    (a+b)/2
     */
    public static void main(String[] args) {
        double a=2.1;
        double b=3.14;
        int n=2;
        char operator='+';
        double result1= calculator(2.1,3.14,'+');
        double result2= result1/2;

        System.out.println("işlem sonucu="+result2);


    }
    public static double calculator(double a, double b, char operator) {
        switch (operator) {
            case '+':
                System.out.println(a + b);
                break;
            case '-':
                System.out.println(a - b);
                break;
            case '*':
                System.out.println(a * b);
                break;
            case '/':
                if (b != 0) {
                    System.out.println(a / b);
                } else {
                    System.out.println("Hata: Sıfıra bölünemez!");
                }
                break;
            default:
                System.out.println("Geçersiz operatör!");
        }
        return a;
    }
}



