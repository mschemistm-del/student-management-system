package day54_lambda_part2;

import java.util.Random;
import java.util.function.Supplier;

public class J04_Supplier {
    public static void main(String[] args) {
        //Supplier özünde "değer değil, tarif bekler". () -> ile sarmalayınca
        // her .get() çağrısında yeni bir random sayı üretir. 🎯
        Supplier<Integer> randomNumberGeneration=()->new Random().nextInt(100);
        System.out.println("randomNumberGeneration.get() = " + randomNumberGeneration.get());
       Supplier< Character > randomChar=()->{
           char ch=(char) (new Random().nextInt(28)+65);
            return ch;
       };
        System.out.println("randomChar.get() = " + randomChar.get());
    }
}
