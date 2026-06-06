package day57_stream;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class J07_SortMethod {
    public static void main(String[] args) {
       List<Integer> list= Arrays.asList(1,3,4,67,43,14,8,26);
       List<Integer>sortList=list.stream()
               .sorted()
               .sorted(Comparator.reverseOrder())

                       .toList();
        System.out.println(sortList);


    }
}
