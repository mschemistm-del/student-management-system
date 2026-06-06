package day49_exception_part_2;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class J01_CheckedException {
    //bir exceptionu iki şekilde handle ederiz; try&catch  bir de throws
    /*
    throws   → "Bu hatayı ben çözemem, sen çöz" der, sorumluluğu devreder
try-catch → "Bu hatayı ben çözüyorum" der, sorumluluğu üstlenir
Altın kural: Hatadan kurtulabiliyorsan try-catch, kurtaramıyorsan throws kullan.
     */

    public static void main(String[] args) throws FileNotFoundException {
        for (int i = 10; i >= 0; i--) {
            System.out.println("kalan süre=" + i);
            saniye(1L);
            System.out.println("süre doldu");
        }
    }

    public static void fileRead() throws FileNotFoundException {  // ✅ throw → throws
        File file = new File("/path");
        FileInputStream fileInputStream = new FileInputStream(file);
    }


    public static void saniye(long saniye) {
        try {
            Thread.sleep(saniye * 1000);
        } catch (InterruptedException e) {
            System.out.println("uyku işlemi yarıda kaldı");
        }
    }
}