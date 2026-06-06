package day54_lambda_part2;

import java.util.function.Consumer;

public class J02_Consumer {
    public static void main(String[] args) {
        //consumer alıcı,,itediğini yazdır,SİZDEN BİRŞEY BEKLER ALDIĞINI PRİNT EDER
        Consumer<String> printer=k-> System.out.println(k+"hoşgeldin");
        printer.accept("adam");

        Consumer<Integer>formula=k-> System.out.println(k-273+"C");
        formula.accept(23);
        Consumer<Double> circleArea=k-> System.out.println("yarıçapı:"+k +"olan dairenin alanı:"+(3*k*k));
        circleArea.accept(3.0);
        Consumer<Integer>loop=k->{ //böyle loop daha güzel
            for (int i=0;i<k;i++){
                System.out.println(i);
            }
        };
        loop.accept(5);
    }
}
