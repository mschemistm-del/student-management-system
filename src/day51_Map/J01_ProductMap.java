package day51_Map;

import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

public class J01_ProductMap {
    public static void main(String[] args) {
       // MEYVELERİN ADI=MEYVELERİN FİYATI
        Map<String,Double> products=new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
        //sıralamnın önemi varsa tree, yoksa hashMap, KOYDUĞUM SIRA ÖNEMLİ İSE;LinkedMap
        products.put("elma",4.56);
        products.put("kiraz",14.56);
        products.put("erik",23.56);
        products.put("karpuz",45.6);
        System.out.println(products);
        System.out.println(products.size());
        System.out.println(products.containsKey("elma"));
        System.out.println(products.containsValue(34.5));
        System.out.println(products.get("ELMA"));
        System.out.println(products.getOrDefault("elma",4.56));
        Set<String> strings = products.keySet();   //products.keySet();alt,enter
        System.out.println(products.values());//values verir
        System.out.println(products.keySet());//key leri verir


    }
}
