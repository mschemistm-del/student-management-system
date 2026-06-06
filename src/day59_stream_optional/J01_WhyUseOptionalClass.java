package day59_stream_optional;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class J01_WhyUseOptionalClass {
    public static void main(String[] args) {
        List<Integer> list= Arrays.asList(1,2,6,8,2,3,4,5,6,7);
        System.out.println("list.get(0) = " + list.get(0));
        String de=null;
        Optional<String>optionalS;
        String a=de.substring(0);
        System.out.println(de);
        // null gelirse handl etsin diye optional var
      //  if (de!=null) yazmamak için

    }
}
