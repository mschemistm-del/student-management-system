package day57_stream;

import java.util.Arrays;
import java.util.List;

public class J03_MapMethod {
    public static void main(String[] args) {
       List<String> list= Arrays.asList("Ahmet","Mehmet","Saffet");

       list.stream().map(k->k.toUpperCase());
       List<String> upperlist=list.stream()
               .map(String::toUpperCase)
               .toList();
        System.out.println(upperlist);






    }
}
