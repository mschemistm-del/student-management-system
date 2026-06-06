package day25_string_part_4;

public class J02_StartWith_EndsWith {
    public static void main(String[] args) {
    String word="Ah met";
    word.startsWith("Ahm"); //Ahm ile başllıyorsa
    word=word.replace(" ","");//boşluğu silmek için
    Boolean result=true;
        System.out.println("result="+result);


        String sentence="Hella world?";
        boolean isquestion=sentence.endsWith("?");
        System.out.println(isquestion);
        String email="xxx@gmail.com";
        boolean isValidEmail=email.endsWith("gmail.com");
        System.out.println("email "+isValidEmail);







    }





}
