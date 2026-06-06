package day_11_loops_for_loop;

import com.sun.tools.javac.Main;

public class j07_PrintAlphabetAToZ {
    public static void main(String[] args) {

        //ascii kodlarına bak
        for (int i = 97; i <=122 ; i++) {
            char letter=(char) i;
            System.out.println(letter);

        }
        System.out.print(".....................");

        for (char i = 'a'; i <= 'z'; i++) {
            System.out.print(i );
            if (i != 'z') {
                System.out.print(',');
            }

        }





    }
}
