package day42_cop_part_4_inheritance3.super_keyword.cons;

public class Child extends Parent{

        //parent delki consu çağır

    //görmesek de
    /*
    public child(){
    super ();
    }

     */
    public boolean havingTeeth;
    public Child(String name, int age, boolean havingTeeth){

        super((name),age);


        this.havingTeeth=havingTeeth;
    }
}
