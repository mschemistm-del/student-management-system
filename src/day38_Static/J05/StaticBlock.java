package day38_Static.J05;

public class StaticBlock {
    public int insVar;

    public static int StaticVar;
    //en önce bir kez
    //BİR ŞEYİ BİR KEZ KULLANACAKSAK STATİC METOTLA YAPARIZ
    static {
        System.out.println("static");
        StaticVar=10;
    }

    {
       //cons tan önce
        //staticten sonra her obje create edilirken
        insVar=10;
        System.out.println("INSTANCE BLOCK");

    }

    public static void main(String[]args){
        StaticBlock staticBlock=new StaticBlock();
        StaticBlock staticBlocK1=new StaticBlock();

        System.out.println("CONS");


    }

}
