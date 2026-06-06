package day58_stream_terminal_operators;

import java.util.Arrays;
import java.util.List;

public class J03_AllMatchMethod {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5);
        //tamamı çift ise true
        boolean result = list.stream()
                .allMatch(k -> k % 2 == 0);
        System.out.println(result);
        System.out.println("***********************");
        List<String > list1 = Arrays.asList("mnvvr","mrv","mbhr","mrym");
        boolean result1=list1.stream()
                .allMatch(k->k.toUpperCase().startsWith("M"));
        System.out.println(result1);
    }
}
