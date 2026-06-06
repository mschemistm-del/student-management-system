package cylce04.week01;

public class J01_Variable {
    public static void main(String[] args) {
        String name="slm mnvvr";
        System.out.println(name);
        System.out.println(name);
        System.out.println(name);
        System.out.println(name);
        /*System.out.println("slm mnvvr1");
        System.out.println("slm mnvvr1");
        System.out.println("slm mnvvr1");
        System.out.println("slm mnvvr1");

         */
        /* java için default data tipleri tam sayılar için int iken
        decimal sayılar için double dır

         */
        //byte short int long ---> tam sayılar için
        byte b=126;  //-128&127
        short s=10006;  //
        int i=1287800876;
        // SONRA float double   ---> ondalıklı saılar
        float f=3.14f; //ben double değeri floata sığdırmak için f koydum.Data kaybetmemek için
        double d=3.14f;
        double price=7.99;
       int newPrice= (int)price;
        System.out.println(newPrice);


    }
}
