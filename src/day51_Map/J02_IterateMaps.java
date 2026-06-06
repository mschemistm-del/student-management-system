package day51_Map;

import java.util.Map;
import java.util.TreeMap;

public class J02_IterateMaps {
    public static void main(String[] args) {
        Map<String,Double> products=new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
        //sıralamnın önemi varsa tree, yoksa hashMap, KOYDUĞUM SIRA ÖNEMLİ İSE;LinkedMap
        products.put("elma",4.00);
        products.put("kiraz",14.00);
        products.put("erik",23.00);
        products.put("karpuz",45.0);
        for (String key : products.keySet()) {
            System.out.println(key.toLowerCase());

        }

        for (Double value : products.values()) {
            value+=value/10;
            System.out.println(value);

        }
        for (Map.Entry<String, Double>eachEntry : products.entrySet()) {

                eachEntry.setValue(eachEntry.getValue() + eachEntry.getValue() / 10);
                System.out.println(eachEntry.getKey() + ": " + eachEntry.getValue());
                products.put("elma",23.90);
                products.put(eachEntry.getKey() , eachEntry.getValue() / 1.10);

            System.out.println(eachEntry.getKey() + ": " + eachEntry.getValue());
            }



        }


    }

