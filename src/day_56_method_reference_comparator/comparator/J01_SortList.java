package day_56_method_reference_comparator.comparator;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class J01_SortList {
    public static void main(String[] args) {
        List<Integer> list=new ArrayList<>(Arrays.asList(1,9,3,6,7,8));
        System.out.println("sırlamadan önce:"+list);
        Collections.sort(list);
        System.out.println("sıraladıktan sonra liste:"+list);
    }
}
