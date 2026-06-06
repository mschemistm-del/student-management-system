package day38_Static.J02;

public class VariableTypes {

    public static int staticVar=20;
    public  int instanceVar=30;
    public static void main(String[] args) {
        System.out.println(staticVar);
        //instance alaa static  blocktan erişim olmaz
       // System.out.println(instanceVar);
        //myMethod();

        //instance alana oluşturmak için newle obje oluştur.
   VariableTypes  variableTypes=new VariableTypes();
    }


    public  void myMethod(){
        // instance olan bir method static alandan da çağrılabilir
        System.out.println(instanceVar);
        System.out.println(staticVar);


    }
}
