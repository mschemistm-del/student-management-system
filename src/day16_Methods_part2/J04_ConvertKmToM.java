package day16_Methods_part2;

import com.sun.tools.javac.Main;

public class J04_ConvertKmToM {
    public static void main(String[] args) {
        //kmyi metreye döndürecek, gelen sonucu cm ye çeviren metotada vereceğim, yani iki metot
      /*
      converKmToM
      int metre=converKmToM(km);
       */
        int km = 15;
        int metre = converKmToM(km);
        System.out.println(metre+" metre");
      int cm= converMToCM(metre);
        System.out.println(cm+" cm");
    }

    public static int converKmToM(int km) {

        return km*1000;
    }
    public static int converMToCM(int metre){
        return metre*100;

    }
}
