package day37_passing_object_to_method.J03;

import java.util.ArrayList;

public class BookStore {
    public static void main(String[] args) {
        Book book1=new Book("IVO ANDRIC","DRINA KOPRÜSÜ",1960);
        Book book2=new Book("MESA SELİMOVIC","DERVIS VE OLÜM",1970);
        Book book3=new Book("NAZAN BEKIROGLU","KEHRİBAR GEÇİDİ",2021);
        ArrayList<Book>books=new ArrayList<>();
        //listeye kitap eklem
        books.add(book1);
        books.add(book2);
        books.add(book3);

        books.addAll(books);
        System.out.println(books);
        for (Book book : books) {
            System.out.println(book);

        }
        System.out.println("**********************");

        //sadece 2021 yılında yazılanları getir
       /*

       if (each.year==2021){
            System.out.println(each);
        }
            for (Book book : books) {
                if (book.author=="NAZAN BEKIROGLU"){
                    System.out.println(book);

                }

        */
        for (Book book:books){
            if (book.year == 2021 && book.author.equals("NAZAN BEKIROGLU")) {
                System.out.println(books);
                break;
                // Bir tane bulduğunda durmasını istiyorsan bunu ekle
            }
            }

    }
}
