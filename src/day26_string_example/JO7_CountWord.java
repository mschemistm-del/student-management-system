package day26_string_example;

public class JO7_CountWord {

    public static void main(String[] args) {

        String sentence="In the world of coding, practice,Practice, and more practice";
        String word="practice";
        sentence=sentence.toLowerCase();
        word=word.toLowerCase();
        /*int counter=0;
        while (sentence.contains(word)){
            sentence=sentence.replaceFirst(word,"");
            System.out.println("var");
            counter++;
      */
        for (int i = 0; i < sentence.length()-word.length(); i++) {
         String   aralık=sentence.substring(i,i+word.length());
         int counter=0;
         if (aralık.equals(word)){
             System.out.println("buldum");
             counter++;

        }





        }
    }
}
