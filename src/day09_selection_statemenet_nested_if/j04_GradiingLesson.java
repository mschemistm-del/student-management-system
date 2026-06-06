package day09_selection_statemenet_nested_if;

public class j04_GradiingLesson {
    public static void main(String[] args) {
        //not veriyoruz
         int not=077;  // 8li tabanda 7den büyükler çalışmaz ondan olayı 077yi okur ama 089u okumaz

        //not sıfır ile 100 arasında ise doğru ASLINDA ARALIK BELİRMEDEN DE SIRAYLA GİDEBİLİRİZ
     if (not>0 & not<=100) {

     }else{
         System.out.println("hatalı not girdiniz");

     }
        //not sıfır ile 100 aradıda değilse print hatalı not girdiniz yazdır.
         if(not>=90 & not<100){
             System.out.println("AA");
         }
         else if(not>=80 & not<90){
             System.out.println("AB");
         }
         else if(not>=70 & not<80){
             System.out.println("CB");
         }
        else if (not<70){ //BURADA SADECE else yazsak da olur
             System.out.println("CC");
         }
        //not 90 ile 100 arası ise AA


        //not 80 ile 90 arasında AB


        //NOT 70 ile 80 arasında ise CB


        //not 70 ten küçükse CC
















    }














}
