package cylce04.week02;

public class J04_ReturnMethod {
    public static void main(String[] args) {
        // (3+5)*(4+5)
      int result1= sum(3,5);
      int result2=sum(4,5);
      int result=multiply(result1,result2);
        System.out.println(result);



    }

    public static int sum(int num1, int num2){

        int sum=num1+num2;
        return sum;
    }
    public static int multiply(int num1, int num2){
        return num1*num2;

    }
}
