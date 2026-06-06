package day34_arraylist_part1;

import java.util.ArrayList;

public class J02_ArraysListMethods {
    public static void main(String[] args) {
        ArrayList<String> list=new ArrayList<>();
        //print list
        System.out.println(list);
        //listeye bir şeyler ekle;
        ((ArrayList<String>) list).add("yumurta");
        ((ArrayList<String>) list).add("süt");
        ((ArrayList<String>) list).add("ekmek");
        System.out.println(list);
        list.add("zeytin");
        System.out.println("zeytin eklendikten sonra");
        System.out.println(list);
        list.add(2,"bal");// araya eleman sıkştırma
        System.out.println(list);
        //eğer listin içindeki eleman sayısı lazımsa
        System.out.println("list.size="+list.size());
        //istenilen indexteteki elemanı almak için
        System.out.println(list.get(0));
        //System.out.println(list.getFirst());
        System.out.println(list.get(list.size()-1));
        // listeyı güncelleme
        //yumurta, s�t, bal, ekmek, zeytin 1 deki süt yağsız süt olsun
        list.set(1,"Yağsız süt");
        System.out.println(list);

        list.remove(3);//ekmeği silelim
        System.out.println(list);
        //zetini silelim
        list.remove("zeytin");
        System.out.println(list); //yani yer göstererek ya da isim yazark silebilirsin
        //bana indexini söyle
        list.indexOf("bal");
        list.add("kaşar peynir");
        list.add("sucuk");

        System.out.println(list.indexOf("bal"));
        list.indexOf("sucuk");
        System.out.println(list.lastIndexOf("sucuk"));

        System.out.println(list);

        System.out.println(list.contains("hellimpeynir"));// bu var mı?
        System.out.println("list="+list);
        //şimdi tek tek silelim
        /*list.remove(0);
        System.out.println(list);
        System.out.println("list="+list);
        list.remove(0);
        list.remove(0);
        System.out.println("list="+list);
        list.remove(0);
        System.out.println("list="+list);
        list.remove(0);
        System.out.println("list="+list);
        System.out.println(list.isEmpty());

         */
        list.clear();
        System.out.println(list);
        //kontrol için isEmpty
        System.out.println(list.isEmpty());



    }
}
