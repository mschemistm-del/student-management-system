package day6;

public class j01mixedOperation {
    public static void main(String[] args) {


        byte num1 = 10;
        short num2 = 20;

        short sum = (short) (num1 + num2);
        int sum1 = (short) (num1 + num2);
        System.out.println(sum1);
        short snum3 = 20;
        float fnum4 = 12.0F;
        float result=snum3*fnum4;
        System.out.println(result);

        System.out.println(snum3 * fnum4);



    }


}
