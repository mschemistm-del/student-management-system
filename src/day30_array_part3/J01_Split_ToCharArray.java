package day30_array_part3;

import java.util.Arrays;

public class J01_Split_ToCharArray {
    public static <Char> void main(String[] args) {
        String names = "Ayse, Bahar, Faruk, Eymen";

        //Ayse
        //Bahar
        //Faruk
        //Eymen
        String[] nameArray = names.split(", ");
        // System.out.println(Arrays.toString(nameArray));
        // System.out.println("nameArray[0]="+nameArray[1]);
        for (String eachName : nameArray) {
            System.out.println(eachName);


            String name="Munevver";
            char[] letters = name.toCharArray();

            System.out.println(Arrays.toString(letters));
            for (char letter:letters) {
                System.out.println(letters);
            }
           int number=1234;
            String numberOfString=""+number;
            for (char c : numberOfString.toCharArray()) {
                System.out.println(c);// şu an sayıları ayrı ayrı karaktere dönüştürdük.

            }







           }
        }




    }
