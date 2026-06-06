package day58_stream_terminal_operators.collectors;

import java.util.*;
import java.util.stream.Collectors;

public class J03_ToCollectionMethod {
    public static void main(String[] args) {
        List<Integer> numbers= Arrays.asList(1,2,6,8,2,3,4,5,6,7);
        Queue<Integer> collect=  numbers.stream()
                .collect(Collectors.toCollection(LinkedList::new));
        System.out.println(collect);


    }
}
