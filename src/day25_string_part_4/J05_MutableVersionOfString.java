package day25_string_part_4;

public class J05_MutableVersionOfString {
    public static void main(String[] args) {

       String string=new String("selam") ;
       string.concat("c.c"); //orjinal stringi değiştirmeden ekliyor
        //string builder yeni inşa ve ekleme
       StringBuilder stringBuilder=new StringBuilder("se");

        System.out.println(string.substring(0,2));
        stringBuilder.append("lam");
        System.out.println("String Builder before append="+ stringBuilder);
        //yani append stringin immutable özlliğini değiştiriyor.
        stringBuilder.append("12");//stringBuilder=selam12

        System.out.println(stringBuilder);
        //made reverse a someword *method1
        StringBuilder stringBuilderq=new StringBuilder("kilim");

        System.out.println(stringBuilderq.reverse());
        //delete of a char.
        String ad1="Samir";
        String ad2="Adamk";
        ad1=ad1.substring(0,ad1.length()-1);
        System.out.println("ad1="+ ad1);
        StringBuilder stringBuilder1=new StringBuilder(ad2);
        stringBuilder1.deleteCharAt(ad2.length()-1);
        System.out.println("stringBuider1="+stringBuilder1);
        //made reverse a someword *method2
        String name="Sami";
        for (int i = name.length()-1; i >=0; i--) {
            System.out.print(name.charAt(i));
            ////made reverse a someword *method3
        StringBuilder stringBuilder2=new StringBuilder(name);
            System.out.println("StringBuilder2.Reverse="+stringBuilder2.reverse());
//stringe de obje oluşturmanın yollarından birisi, new, birisi string name,
        }




    }





}
