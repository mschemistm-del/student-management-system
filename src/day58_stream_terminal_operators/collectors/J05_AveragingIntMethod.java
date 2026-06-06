package day58_stream_terminal_operators.collectors;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class J05_AveragingIntMethod {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 2, 6, 8, 2, 3, 4, 5, 6, 7);
        //bir listedeki sayılarına averag  bulmaya bakalım
        double avg = numbers.stream()
                .collect(Collectors.averagingDouble((Integer::intValue)));
        System.out.println(avg);
    }
}
