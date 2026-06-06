package day26_string_example;

public class J04_SessizHarfler {
    public static void main(String[] args) {
        String word="Bilginomist";
        int numberOfConsonantLetter=consonantletter(word);

        System.out.println(numberOfConsonantLetter);

    }

    private static int consonantletter(String word) {
        //başka metot kullancaksak return, direk kullancaksak void
        return word.length()-    JO3_SesliHarfler.countVowels(word);

    }
}
