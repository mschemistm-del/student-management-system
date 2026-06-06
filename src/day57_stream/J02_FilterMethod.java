package day57_stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class J02_FilterMethod {
    public static void main(String[] args) {
      List<Integer> list=Arrays.asList(1,2,3,4,5,6);
     // Predicate<Integer> filterEven=k->k%2==0;
        Stream<Integer>integerStream=list.stream();
      List<Integer>evenNumbers=integerStream
    .filter(k->k%2==0)
   .toList();
//collect(Collectors.toList());
        System.out.println("evenNumbers = " + evenNumbers);

}
}
