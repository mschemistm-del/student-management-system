package day38_Static.J03;

public class Birthday {
     public static void main(String[] args) {
          Cake mehmet=new Cake(74);
          mehmet.eatNumberOfSlice(1);
          System.out.println(mehmet.totalnumberOfSlice);

          Cake arif=new Cake();
          arif.eatNumberOfSlice(3);
          System.out.println("Mehmet'in pastasından kalan: " + mehmet.totalnumberOfSlice);

          Cake ali=new Cake(3);
      ali.eatNumberOfSlice(3);
          System.out.println("Mehmet'in pastasından kalan: " + mehmet.totalnumberOfSlice);


     }





}
