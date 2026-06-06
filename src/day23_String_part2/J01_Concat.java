package day23_String_part2;

public class J01_Concat {
    public static void main(String[] args) {
       String firstname="Sami";
       String lastname="Mutlu";

       String fullname=firstname+" "+lastname;
      String fullname2= firstname.concat(lastname);
        System.out.println("fullname2="+fullname2);

        String food1="kiraz ";
        String food2="elma ";
        String food3="nektar ";
       String fruit= food1.concat(food2).concat(food3);
        System.out.println("fruit="+" "+fruit);

        int one=1;
        int two=2;
        String one1=one+ "";// int-> string
        String two2=two+ "";
        String numbers= one1.concat(two2);
        System.out.println("numbers="+" "+numbers); //concat stringle çalışır,inti
        // dönüştürdüğünde de sayı olarak değil sitring olarak algılar









    }








}
