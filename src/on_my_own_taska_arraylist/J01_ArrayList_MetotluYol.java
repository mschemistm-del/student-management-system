package on_my_own_taska_arraylist;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class J01_ArrayList_MetotluYol {
    public static  ArrayList<String> shoppinglist = new ArrayList<>(Arrays.asList("KİRAZ","SEFTALI","ELMA"));
    public static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("ilk listem="+shoppinglist);
        malzemeEkle();
        listeyYaz();
        listeyiGüncelle();
        System.out.println("listenin son hali:"+shoppinglist);


    }




    public static void malzemeEkle() {
        System.out.println("eklenecek malzeme: ");
        String malzeme=scanner.nextLine();
        shoppinglist.add(malzeme);
        System.out.println("malzeme eklendi="+malzeme);
    }
    public static void listeyYaz() {
        System.out.println("yeni listemiz="+shoppinglist);
    }
    public static void listeyiGüncelle() {
        System.out.println("HANGİ SIRADAKİ ÜRÜN GÜNCELLENSİN");
        int malzemesıra=scanner.nextInt();
        scanner.nextLine();
        System.out.println("yeni malzeme adı:");
        String güncelmalzeme=scanner.nextLine();


        if(malzemesıra>0&&malzemesıra<=shoppinglist.size()){
            shoppinglist.set(malzemesıra-1,güncelmalzeme);
            System.out.println("güncellenmiş yeni liste="+shoppinglist);
        }else {
            System.out.println("geçersiz sıra");
        }

    }
}
