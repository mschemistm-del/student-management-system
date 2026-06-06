package day57_stream;

import java.util.Arrays;
import java.util.List;

public class J04_ForEach {
    public static void main(String[] args) {
     List<String>list= Arrays.asList("Salih x", "MERYEM B", "AYSE Y") ;

      list.stream()
              .forEach(k->
                      System.out.println(""+k.charAt(0)+k.charAt(k.indexOf(" ")+1)));




    }
}
