package day27_sixthRecap;

public class J01_DeleteFirstAndLastWords {
    public static void main(String[] args) {
        String sentence="Ali ata bak.";
        String result=DeleteFirstAndLastWords(sentence);
        System.out.println(result);

    }

    public static String DeleteFirstAndLastWords(String sentence) {
     int ilk=sentence.indexOf(" ");
     int son=sentence.lastIndexOf(" ");// yani ata kelimesinin yerini tarif ettik, sonra boşlukları kırptık
     String result=sentence.substring(ilk,son).trim()+sentence.charAt(sentence.length()-1);
     return result;




    }
}
