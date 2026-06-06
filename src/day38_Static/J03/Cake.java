package day38_Static.J03;

public class Cake {
  public int totalnumberOfSlice;
  public int sliceNumber;
  public Cake(){

  }
  public  Cake (int totalnumberOfSlice){
    this.totalnumberOfSlice = totalnumberOfSlice;

  }

  public Cake(int totalnumberOfSlice, int sliceNumber) {
    this.totalnumberOfSlice = totalnumberOfSlice;
    this.sliceNumber = sliceNumber;
  }

  public void eatNumberOfSlice(int  sliceNumber){

    this.totalnumberOfSlice -= sliceNumber;



  }







    }







