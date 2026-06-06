package day24_String_part2;

public class J04_FirstWord {
    public static void main(String[] args) {
        //get first word(ilk kelimeyi veren metot yaz
        String sentence = "Ali Ata bak";
        String firsWord = getFirstWord(sentence);


    }

    public static String getFirstWord(String sentence) {

        String result = sentence.substring(0, sentence.indexOf(" "));

        System.out.println(result);


        return result;
    }
}



