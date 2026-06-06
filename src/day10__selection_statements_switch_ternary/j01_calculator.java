package day10__selection_statements_switch_ternary;

public class j01_calculator {
    public static void main(String[] args) {
        double num1=100, num2=80;
        // +-/*
        char operator='*' ;
        if (operator=='+'){
            System.out.println("toplam=" +(num1+num2));
        }else if (operator=='-'){
            System.out.println("Fark=" + (num1-num2));
        } else if (operator=='/') {
            System.out.println("bölüm="+ (num1+num2));
        } else if (operator=='*') {
            System.out.println("çarpım="+ (num1*num2));
        }else{
            System.out.println("hatalı işlem");
        }


        switch (operator){
            case '+':
                System.out.println("toplam=" +(num1+num2));
                break;
            case ('-'):
                System.out.println("Fark=" + (num1-num2));
                 break;

            case('/'):
                System.out.println("bölüm="+ (num1+num2));
                break;
            case('*'):
                System.out.println("çarpım="+ (num1+num2));
                break;

        }

    }
}
