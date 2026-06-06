package day33_lang_classes;

public class J01_WrapperClasses {
    public static void main(String[] args) {
        String ten="10 ";
        System.out.println(ten+1);//101 okur
        System.out.println(Integer.valueOf(ten.trim())+1);

        String decimal="3.14";

        //System.out.println(decimal+1);
        System.out.println(Double.valueOf(decimal)+1);
        System.out.println(Integer.MAX_VALUE);

        boolean b1=true;
        System.out.println(b1);;
        System.out.println(Boolean.valueOf("TRUE"));
        boolean cevap = false;
        if (Boolean.valueOf(cevap)){
            System.out.println("string booleana dönüştü");
        }
        


        }




    }

