package day_10_third_week_recap;

public class j01_Revenue {
    public static void main(String[] args){
        // ürün fiyatını ,alınacaktoptan sayısını gir ve sonra ödenecek ücret(revenue)
        // 5000den fazlaysa %10 azalt(discount),net revenue indirimli olsun

        double price=119.9988;
        int quantity=100;
        double Revenue=price*quantity;
        System.out.println(Revenue);
        if(Revenue>5000){
            double discount=Revenue*0.1;
            Revenue=Revenue-discount;
            System.out.println(Revenue);
        }

// ŞÖYLE DE OLUR:REVENUE-=DİSCOUNT;






    }














}
