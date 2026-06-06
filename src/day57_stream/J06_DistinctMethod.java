package day57_stream;

import java.util.Arrays;
import java.util.List;

public class J06_DistinctMethod {
    //distinct ;eşşiz olanları alıyor, sadce unique
    public static void main(String[] args) {
      List<Integer> list= Arrays.asList(1,2,2,3,4,5,6,7,8,6,8);
      List<Integer>list1=list.stream().distinct().toList();
        System.out.println(list1);



    }
}
