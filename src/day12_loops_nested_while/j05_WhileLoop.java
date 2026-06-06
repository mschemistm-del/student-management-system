package day12_loops_nested_while;

public class j05_WhileLoop {


    public static void main(String[] args) {

        for (int i = 1; i <= 11; i++) {
            System.out.println(i);
        }
        int num = 1;
        while (true) {
            System.out.println(num++);
            if (num == 5) {
                break;

            }


        }
    }   }