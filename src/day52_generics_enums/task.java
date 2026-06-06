package day52_generics_enums;

import java.util.Scanner;

public class task {

    public enum Operation{
        add,
        substract,
        multiply,
        divide


    }

    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        System.out.println("please select a caltulator operation");
        System.out.println("1.add");
        System.out.println("2.substract");
        System.out.println("3.multiply");
        System.out.println("4.divide");
        System.out.println("please enter your choice");
        int choice=scanner.nextInt();

       Operation operation;

        switch (choice) {
            case 1:
                operation = Operation.add;
                break;
            case 2:
                operation = Operation.substract;
                break;
            case 3:
                operation = Operation.multiply;
                break;

            case 4:
                operation = Operation.divide;
                break;
            default:
                System.out.println("invalid choice!");
                return;
        }
            System.out.println("please enter the firs operand: ");
            double num1 = scanner.nextDouble();
            System.out.println("please enter the second operand");
            double num2 = scanner.nextDouble();

            double result = 0;

            switch (operation) {
                case add:
                    result = num1 + num2;
                    break;
                case substract:
                    result = num1 - num2;
                    break;
                case multiply:
                    result = num1 * num2;
                    break;
                case divide:
                    if (num2 == 0) {
                        System.out.println("cannot divide by zero");
                        return;
                    }
                    result = num1 / num2;
                default:
                    break;

            }
                System.out.println("result is:"+result);
                scanner.close();

            }



    }


