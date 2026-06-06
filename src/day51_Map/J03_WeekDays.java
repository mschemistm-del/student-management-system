package day51_Map;

import java.util.Map;
import java.util.TreeMap;

public class J03_WeekDays {
    public static void main(String[] args) {
        Map<Integer,String>daysTurkiye=new TreeMap<>() ;
        daysTurkiye.put(1,"pazartesi");
        daysTurkiye.put(2,"salı");
        daysTurkiye.put(3,"çarşamba");
        daysTurkiye.put(4,"perşembe");
        daysTurkiye.put(5,"cuma");
        daysTurkiye.put(6,"cumartesi");
        daysTurkiye.put(7,"pazar");
        System.out.println("daysTurkiye = " + daysTurkiye);
        Map<Integer,String>daysUS=new TreeMap<>() ;

        System.out.println("daysUS = " + daysTurkiye.get((1 + 6) % 8));


    }
}
