package day24_String_part2;

public class J03_Substirng {

    public static void main(String[] args) {
      String str="SENTENCE";
     String sub= str.substring(3,6);
        System.out.println("sub="+sub);
        String result="yaklaşık 23.000 sonucu bulundu (0.33 saniyede)";
        //bu bilgideki parantezin içini söyle
        int indexOfFirstPar=result.indexOf("("); //önce parantezi buldur
        int indexOfLastPar=result.indexOf(")");//son parantezi buldur
        String seconds=result.substring(indexOfFirstPar+1,indexOfLastPar); //prantezden sonrsını yazdır
        System.out.println("seconds="+seconds);



    }
}
