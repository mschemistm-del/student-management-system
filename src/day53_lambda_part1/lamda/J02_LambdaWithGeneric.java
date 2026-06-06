package day53_lambda_part1.lamda;

public class J02_LambdaWithGeneric {
    public static void main(String[] args) {

        //1.PARAMATRE               2.paramatre dönüş tipi
       Combine<String,String,          String> StringCombine=(t,k)->t+k;

       String accept=StringCombine.accept("ali","veli");
        System.out.println(accept);

        Combine<Integer,Integer,Integer>integerCombine  =(t,k)->t+k;

        Integer accept1=integerCombine.accept(5,6);
        System.out.println(accept1);


    }
}
