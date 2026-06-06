package day25_string_part_4;

public class J01_Contains {
    public static void main(String[] args) {
        String mySentence = "Ali ata bak";
        String aranan = "ata";
        if (mySentence.contains(aranan)) {
            System.out.println("bulundu");

        } else {
            System.out.println("bulunamadı");
        }
        //aşağıda stringi int yapıp indeks olarak arattık
        int konum=mySentence.indexOf(aranan); //aranan kelimenin konumunu tanımlıyoruz.artık sayı oldu
        if (konum>=0){     //sayı varsa demek ki var bu keime
            System.out.println("bulundu");
        }else{
            System.out.println("bulunamadı");
        }
    }




}
