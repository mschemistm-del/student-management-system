package day53_lambda_part1.lamda;

public class J01_LamdaIntro {

    public static void main(String[] args) {

     /*public static boolean isEven (int a){

         if(a%2==0){
             return true;

         }
         else{
             return false;
         }
        }

      */
       // functional interface ile metotsuz çözdük
        IsEven isEven=(k)->{
            System.out.println(k%2==0);

        };
        isEven.test(2);


        Square sq=l-> System.out.println(l*l);//iki sayı olunca parantezsiz ve güzel parantez olmadan
        sq.square(4);





    }


}
