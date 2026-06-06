package day48_exception_part1;

public class J01_Uncheckexception {
    public static String a;
    public static void main(String[] args) {

        //arithmeticException
        //run yani ancak çalıştırınca görürsün
        /*
        System.out.println(10/0);
        //üstteki yanlışsa alttakine geçmez
        for (int i = 10; i <0 ; i++) {
            System.out.println(i);

         */
        //
        //System.out.println(a.substring(0));
        //a null olarak tanımlandı
     // bu doğrusu String ten="10";
       // System.out.println(Integer.valueOf(ten));
        /*String ten="a";
        System.out.println(Integer.valueOf(ten));

         */
        System.out.println(Math.pow(0,0));
        String sentence="sepette 10 elma var";
        int firstSpace=sentence.indexOf(" ");
        int elmanınYeri=sentence.indexOf("elma");
        String elmaSayısı=sentence.substring(firstSpace,elmanınYeri).trim();
        System.out.println(Integer.parseInt(elmaSayısı)+1);// parseInt ya da valueInt stringi sayıya çevirir
        String name="munevver";
        System.out.println(name.charAt(7));
       Object a="234";    //Oobject clası tüm clasların babası
        System.out.println((String) a);

        AParent aChild=new AChild();
        System.out.println((AChild)aChild);



    }








    }

