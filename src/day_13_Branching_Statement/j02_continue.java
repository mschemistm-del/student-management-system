package day_13_Branching_Statement;

public class j02_continue {


    public static void main(String[] args) {
        //1 den 1000 ekadar aklımda bir tane tek sayı tuttum

        int aklimdakiSayi=77;
        for (int tahmin = 1; tahmin <= 1000; tahmin++) {
            if (tahmin%2==0){
                continue;
            }

            System.out.println("tahminim"+tahmin);
            if (tahmin==aklimdakiSayi){
                System.out.println("Aranan sayi:"+tahmin);
                System.out.println("buldun");
                break;
            }
        }



    }
}
