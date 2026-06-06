package day57_stream;

import java.util.Arrays;
import java.util.List;

public class J05_ReduceMethod {
    public static void main(String[] args) {
        List<Integer> list= Arrays.asList(1,2,3,4,5);

               // .reduce(0, (a,b)->a+b);
               // Stream<Integer> sum=list.stream();
                int sum=list.stream()
                  .reduce(Integer::sum).get();
        System.out.println(sum/list.size());








    }
}
