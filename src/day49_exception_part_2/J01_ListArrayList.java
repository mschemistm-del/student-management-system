package day49_exception_part_2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class J01_ListArrayList {
    public static void main(String[] args) {   //polimorfizim solda baba sağda çocuk
        List<String> list=new ArrayList<>();
        list.add("sml");

        list.addAll(Arrays.asList("sml","mnvvr"));
        list.retainAll(Arrays.asList("sml","mnvvr"));
        System.out.println("list.get(0) = " + list.get(0));
        System.out.println("list.add(\"sml\") = " + list.add("sml"));
        System.out.println("list.add(null) = " + list.add(null));


/*MetotAnlamıretainAll(liste)Sadece bu listede olanları tut, geri kalanı silremoveAll(liste)Bu listede olanları sil, geri kalanı tut
 */
       List<String> list1= Arrays.asList("a", "b", "c", "d");
        System.out.println("list1 = " + list1);
        list1.add("m");
        System.out.println("Arrays.asList(\"a\",\"b\",\"c\",\"d\") = " + Arrays.asList("a", "b", "c", "d"));
        System.out.println(list1);
    //we can not modifiy list after creating
     List<String> strings= List.of("a","b");
        System.out.println(strings);
        strings.add("d");
        System.out.println(strings);



}
}