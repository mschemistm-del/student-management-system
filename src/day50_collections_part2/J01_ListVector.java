package day50_collections_part2;

import java.util.Arrays;
import java.util.Vector;

public class J01_ListVector {

    public static void main(String[] args) {
        Vector <String>list=new Vector<>();
        list.addAll(Arrays.asList("A","B","C",null));
        System.out.println("list = " + list);
        //vector arryas listin aynısı sadece syncronazation
        System.out.println("list.get(0) = " + list.get(0));
        list.remove(0); //çıkar
        System.out.println("list.remove(\"A\") = " + list.remove("A"));//"A" var mı diye boleon sormak demek

    }
}
