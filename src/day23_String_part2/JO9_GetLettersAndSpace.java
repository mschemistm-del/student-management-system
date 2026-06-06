package day23_String_part2;

public class JO9_GetLettersAndSpace {
    public static void main(String[] args) {
       String word="1vqr3274xvw46rvnjq03=[95";
       //VERİLEN STRİNGDEKİ KAAKTERLERİ VE BOŞLUKLARI ALAN VE YENİ BİR STRİNG YAPAN PROGRAMI YAZACAĞIZ

        //münevver , nuofüyds
        String result="";
        for (int i = 0; i <word.length() ; i++) {

            char each=word.charAt(i);
            if ((each>='a'&& each<='z')||(each>='A'&& each<='Z'||each==' ')){
                result+=each;
                System.out.println(result);

                }




            }





        }






    }





