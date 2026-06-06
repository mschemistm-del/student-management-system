package cylcle02_Week03.week04.Task;

public class BookClass_heap {
    public static void main(String[] args) {
       BookClass book1=new BookClass();
        book1.tittle="Okuyalım";
        book1.authorPrice=10.000;

        book1.quantityofsales = 5000;
        if (book1.quantityofsales>1000){
            System.out.println("book is high demand");
            book1.publisheryear=2023;

            System.out.println(book1.tittle);

            System.out.println(book1.publisheryear);
        }

        }



    }






