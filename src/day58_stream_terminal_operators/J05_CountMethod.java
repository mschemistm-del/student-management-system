package day58_stream_terminal_operators;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class J05_CountMethod {
    public static void main(String[] args) {
        List<String > names = Arrays.asList("mnvvr","bl","sami","bhr","mrym","lütfi");
        //baş harfi s olanlar çıksın
        //son harfi i olanlar çıksin


        List<String> filtered = names.stream()
                .filter(k->!k.startsWith("s"))
                .filter(k->!k.endsWith("i"))
                .collect(Collectors.toList());


        System.out.println(names);


        System.out.println(filtered.size()); // 3
        System.out.println(filtered);        // [mnvvr, bl, bhr, mrym]




    }
}
