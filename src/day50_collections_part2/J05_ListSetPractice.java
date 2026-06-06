package day50_collections_part2;

import java.util.*;

public class J05_ListSetPractice {
    public static void main(String[] args) {

        List<String> names=new ArrayList<>();
        names.addAll(Arrays.asList("ayse","bahar","nesibe","zehra","zehra"));
        Set<String >uniqueName=new HashSet<>(names);
        System.out.println(uniqueName);
        List<Integer> numbers=new ArrayList<>(Arrays.asList(1,2,3,4,1,2));

        // 1. Önce Set'e atarak tekrarları temizle
        Set<Integer> set = new HashSet<>(numbers);

// 2. Sonra bu Set'i tekrar bir List'e dönüştür
        List<Integer> uniqueList = new ArrayList<>(set);

        System.out.println(numbers.size() == uniqueList.size());


    }
}

