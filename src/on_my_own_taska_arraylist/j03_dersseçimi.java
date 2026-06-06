package on_my_own_taska_arraylist;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

import static on_my_own_taska_arraylist.J01_ArrayList_MetotluYol.scanner;

public class j03_dersseçimi {
    public static void main(String[] args) {
        ArrayList<String> dersler=new ArrayList<>(Arrays.asList("fizik","kimya","matematik"));
        Scanner sc=new Scanner(System.in);
        Boolean DersAlabilirsin=true;
        System.out.println("*********Yeni ders yılın hayırlı olsun***********");
        while (DersAlabilirsin){
            System.out.println("\nişlem Seçin:(1:dersleri sırala,2:yeni ders seçin, 3:ders değiştir, 4:yeniden sırala,6:ders seçimi bitti)");
            System.out.println("seçiminizi yazdırın");
            int seçim= sc.nextInt();
            sc.nextLine();
            if (seçim==1){
                System.out.println("Dersleriniz="+dersler);
            } else if (seçim==2) {
                System.out.println("yeni ders seçin");
                String yeniders=scanner.nextLine();
                dersler.add(yeniders);
                System.out.println("yeni ders atandı:"+yeniders);

            } else if (seçim==3) {
                System.out.println("hangi sıradaki dersi değiştiremek istersin:");
                int sira = sc.nextInt();
                sc.nextLine();
                System.out.println("güncel liste: " + dersler);


                if (sira > 0 && sira <= dersler.size()) {
                    System.out.println("yerine hangi ders gelsin");
                    String yeniders = sc.nextLine();
                    dersler.set(sira - 1, yeniders);
                    System.out.println("başarı ile değiştirildi");
                    System.out.println("güncel liste: " + dersler);
                } else {
                    System.out.println("geçersiz sıra");

                }

            } else if (seçim==4) {
                    System.out.println();
                    System.out.println("güncel liste: "+dersler);
                } else if (seçim==6) {
                System.out.println("ders seçimi tamamlandı");
               DersAlabilirsin=false;
            }

        }
    }
}
