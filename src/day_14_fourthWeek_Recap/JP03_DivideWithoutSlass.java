package day_14_fourthWeek_Recap;

public class JP03_DivideWithoutSlass {

    public static void main(String[] args) {
        int num1=18;
        int num2=3;
        int counter=0;
        while (true){
            if(num1==0){
                break;
            }
            num1 = num1-num2;
            counter++;

        }
        System.out.println(counter);
    }
}
