package day33_lang_classes;

public class J06_Math {

    public static void main(String[] args) {
       //Math.abs()  mutlak değer
        Math.max(100,450);
        System.out.println( Math.max(100,450)); // büyük değer //double longu da kapsar
        System.out.println( Math.abs(-100));// mutlak değer
        System.out.println( Math.pow(10,4));//üs
        System.out.println( Math.sqrt(10000));//(karekök
        System.out.println( Math.round(4.5));// yuvarlama
        System.out.println( Math.ceil(4.5));//yukari  yuvarlama
        System.out.println( Math.floor(4.5));// aşağı yuvarlama


        System.out.println((int)(Math.random()*100));

   //"0 ile 1 arasında rastgele bir sayı üret, bunu 100 ile genişlet,
        // virgülden sonrasını atıp tam sayıya çevir ve ekrana yaz."
        //Math.random() sadece 0 ile 1 arası verdiği için, bunu 100 ile çarparak aralığı
        // 0.0 ile 99.99... arasına çekmiş olursun.
        //Math.random() * 100 sonucu örneğin 55.67 ise, başına (int) koyduğun an Java ondalık kısmı (.67) çöpe atar ve elinde sadece 55 kalır.
        //
        //Not: Parantezlerin (Math.random() * 100) şeklinde tüm işlemi kapsaması kritiktir;
        // yoksa Java sadece 0'ı int'e çevirir ve hep 0 sonucunu alırsın.
        System.out.println((int)(Math.random()*100+900)); // aralığı genişlettik
        System.out.println(Math.PI);






    }
}
