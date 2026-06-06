package day26_string_example;

public class JO3_SesliHarfler {
    public static void main(String[] args) {
        //user dan gelen kelimedeki sesli harfleri sayanbir metod yazalım
        String word = "Adam";
        int count=countVowels(word);

        System.out.println("count="+countVowels(word));

    }

    public static int countVowels(String word) { //burası sayma makinesi
         int counter=0;
        for (int i = 0; i < word.length(); i++) {
            char each=word.charAt(i);
            if (isVowel(each)){
                counter++;
            }

        }
        return counter;
    }
    public static boolean isVowel(char each){
        return each== 'a'||
                each=='e'||
                each=='o'||
                each=='ö'||
                each=='u'||
                each=='i'||
                each=='A'||
                each=='E'||
                each=='I'||
                each=='U'||
                each=='O';



    }



}