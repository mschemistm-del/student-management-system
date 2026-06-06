package day10__selection_statements_switch_ternary;

public class J04_TernasryPositiveNegativeNumber {
    public static void main(String[] args) {
        int numara=0;
 /*
        String result="";
        if (numara>0){
            result="positive";
        }else{
            result="negative";
        }
        System.out.println(result);

*/


        System.out.println((numara>0) ? "positive" : "negative");

        System.out.println((numara>0) ? "positive": (numara==0)  ? "zero":"negative");




    }







}
