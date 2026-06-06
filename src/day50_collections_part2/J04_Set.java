package day50_collections_part2;

import java.util.*;

public class J04_Set {
    public static void main(String[] args) {

        Set<Integer>hashSet=new HashSet<>();

        hashSet.add(1);
        hashSet.addAll(Arrays.asList(5,2,3,-1,-3));
        System.out.println(hashSet);
        Set<String>LinkedSet=new LinkedHashSet<>();
        System.out.println(LinkedSet.add("a"));
        LinkedSet.add("A");
        LinkedSet.add("b");
        LinkedSet.add("B");
        System.out.println(LinkedSet);
        Set<String>letters=new TreeSet<>(String.CASE_INSENSITIVE_ORDER);
        letters.add("A");
        letters.add("A");
        letters.add("b");
        letters.add("B");













    }
}
