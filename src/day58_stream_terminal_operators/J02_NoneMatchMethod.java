package day58_stream_terminal_operators;

import java.util.Arrays;
import java.util.List;

public class J02_NoneMatchMethod {
    public static void main(String[] args) {
        List<Integer> list= Arrays.asList(1,2,3,4,5);
        boolean result=list.stream()
                // hiç tek eleman yoksa true döner, varsa false
                //her biri çift ise true
                .noneMatch(k->k%2!=0);
        System.out.println(result);





    }
}
