package homeworks.homeworks_03_maps;

import java.util.HashMap;
import java.util.Map;

public class Task_3 {
    public static void main(String[] args) {
        Map<String, String> employeeMap = new HashMap<>();
        //bir çalışan listesi yap;
        //kadın ve erkek sayısını bul
        // tüm M=> erkek, tüm F=> kadın yap
        {
            employeeMap.put("AYSE", "F");
            employeeMap.put("BAHAR", "F");
            employeeMap.put("ALİ", "M");
            employeeMap.put("EREN", "M");
            employeeMap.put("EMRE", "M");
            employeeMap.put("AHMET", "M");
            employeeMap.put("ZEYNEP", "F");
            //KADINVE EERKEK SAYISI?
            int femaleCounter = 0;
            for (String value : employeeMap.values()) {
                if (value.equalsIgnoreCase("F"))
                    femaleCounter++;


            }
            System.out.println(femaleCounter);
        }
        for (Map.Entry<String, String> entry : employeeMap.entrySet()) {
            if (entry.getValue().equalsIgnoreCase("F")) {
                System.out.println("entry.getKey() = " + entry.getKey());

            }
        }

        // tüm M=> erkek, tüm F=> kadın yap
        for (Map.Entry<String, String> entry : employeeMap.entrySet()) {
            if (entry.getValue().equalsIgnoreCase("F")) {
                employeeMap.put(entry.getKey(), "Female");
            } else {
                employeeMap.put(entry.getKey(), "male");
            }
            System.out.println(employeeMap);
        }
    }
}
