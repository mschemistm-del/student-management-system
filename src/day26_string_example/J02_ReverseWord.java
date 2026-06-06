package day26_string_example;

public class J02_ReverseWord {
    public static void main(String[] args) {
        //önce bir veriable tanımla ve içine string değeri koy
        String word="ayse";

        //oluşturulan metod çağır oluşturulan kelimeyi  koy
        String result=reverseWord2(word);
        System.out.println("result="+result);
        // dondürmek için void yazma , sadece yazdıracaksna void koy

    }
     public static String reverseWord(String word){
         String result="";// boş kutu oluştur
         for (int i = word.length()-1; i >=0 ; i--) {

             char letter=word.charAt(i);
             result=result+letter;

         }
         return result;   //boş kutu oluştur+ sondan başa git+ her harfi kutuya ekle+kutuyu döndür

    }
    public static String reverseWord2(String word){
        StringBuilder stringBuilder=new StringBuilder(word);
       return stringBuilder.reverse().toString();


    }



}
