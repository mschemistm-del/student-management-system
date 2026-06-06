package day57_stream;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class J09_LimitMethod {
    public static void main(String[] args) {
       List<Integer> list=Arrays.asList(1,2,3,4,5);
        List<Integer>list1=list.stream()
                .sorted(Comparator.reverseOrder())
                .limit(3)
                .sorted()
                .toList();
        System.out.println(list1);
    }
}
