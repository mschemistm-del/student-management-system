package day24_String_part2;

public class J02_LastIndexOf {

    public static void main(String[] args) {
       String str="Bilginomist";
       int indexOfFirstI=str.indexOf("i");
        System.out.println(indexOfFirstI);
       int indexOfSecondI=str.indexOf("i",indexOfFirstI+1);
        System.out.println(indexOfSecondI);
       int indexOfThirdI=str.indexOf("a",indexOfSecondI+1);
       int indexOfLastI=str.lastIndexOf("a");
        System.out.println(indexOfLastI);





    }


}
