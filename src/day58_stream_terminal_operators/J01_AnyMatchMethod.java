package day58_stream_terminal_operators;

import java.util.Arrays;
import java.util.List;

public class J01_AnyMatchMethod {
    public static void main(String[] args) {
        List<Integer> list= Arrays.asList(1,2,3,4,5);
        boolean result=  list.stream()
                // predicate fonk kullanarak bir sonuç döndürdü.Bir streami tek tek inceledi.
                .anyMatch(k->k%2==0);

        System.out.println(result);









    }
}
