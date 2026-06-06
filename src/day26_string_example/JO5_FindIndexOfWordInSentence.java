package day26_string_example;

public class JO5_FindIndexOfWordInSentence {
    public static void main(String[] args) {
        String str1="First solve the problem. Then write the code";
        String str2="solve";
        findIndexOfWordInSentence(str1,str2);

    }

    public static void findIndexOfWordInSentence(String sentence, String word) {
        if (sentence.indexOf(word)>=0){
            System.out.println(word.indexOf(word));

        }else {
            System.out.println("no found");
        }

    }
}
