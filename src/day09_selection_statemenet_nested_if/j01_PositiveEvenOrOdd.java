package day09_selection_statemenet_nested_if;

public class j01_PositiveEvenOrOdd {
    public static void main(String[] args) {
        //tamsayı numara al
        //sayının positve oldugunu kontrol et
        //sayının cift yada tek oldugunu kontrol et yani ikiye bölümünden kalan sıfırsa
        //sayı positive degilse o zaman hatalı diye ekrana yazdır
        int numara=-21;
        if (numara>0) {
            if (numara % 2 == 0) {
                System.out.println("bu sayı positive ve cift sayıdır");
            } else {
                System.out.println("bu sayı positive ve tek sayıdır");
            }
        }else {
            System.out.println("hatalı numara");



        }







    }





}
