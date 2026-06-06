package cylcle02_Week03.week04.Task;

import java.util.concurrent.atomic.AtomicInteger;

public class BookClass {

    public int quantityofsales;
    public int publisheryear;
    //Alanlar tittle, author price
    //constructor +print metod yaz ve objeler oluştur ve bu objeleri yaz
    String tittle;
    double authorPrice;
    public class bookClass {
        public String tittle;
        public double authorPrice;
        public double quantityofsales;
        public bookClass (String title, double authorPrice, double quantityOfSales, int publisherYear) {
            this.tittle = title;
            this.authorPrice = authorPrice;
            this.quantityofsales = quantityOfSales;
            this.publisheryear = new AtomicInteger(publisherYear);
        }

        public AtomicInteger publisheryear = new AtomicInteger();

        public void start(){

            System.out.println("book is ready");
        }
        public void reprint(){

            System.out.println("book is high demand");
        }





    }

    @Override
    public String toString() {
        return "BookClass{" +
                "quantityofsales=" + quantityofsales +
                ", publisheryear=" + publisheryear +
                ", tittle='" + tittle + '\'' +
                ", authorPrice=" + authorPrice +
                '}';
    }
}


