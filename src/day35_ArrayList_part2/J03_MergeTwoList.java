package day35_ArrayList_part2;

import java.util.ArrayList;
import java.util.Arrays;

public class J03_MergeTwoList {
    public static void main(String[] args) {

        ArrayList<String> list1=new ArrayList<>(Arrays.asList("s","m","l"));
        ArrayList<String> list2=new ArrayList<>(Arrays.asList("M","N","V","R"));
        ArrayList<String> merged=new ArrayList<>(list1);
        merged.addAll(list2);
        System.out.println(merged);












    }
}
