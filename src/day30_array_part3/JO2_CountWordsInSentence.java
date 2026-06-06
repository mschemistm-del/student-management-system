package day30_array_part3;

import java.util.Arrays;

public class JO2_CountWordsInSentence {

    public static void main(String[] args) {
     String sentence="Ali ata bak";
        System.out.println(sentence.split(" ").length);// cümleyi parçala ve uzunluğunu say
        System.out.println(sentence.toCharArray().length);

        String name="Munevver";
        char chM='M';
        String strA="A";
        char []charArray=name.toCharArray();
        String []strArray=name.split("");
        System.out.println("Arrays.toString.(charArray)="+ Arrays.toString(charArray));
        System.out.println("Arrays.toString.(strArray)="+ Arrays.toString(strArray));





    }

}

