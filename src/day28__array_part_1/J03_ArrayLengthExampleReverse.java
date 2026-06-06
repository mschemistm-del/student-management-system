package day28__array_part_1;

public class J03_ArrayLengthExampleReverse {
    public static void main(String[] args) {
       int[] orjinal={1,2,3,4};
        System.out.println(orjinal[0]);
        System.out.println(orjinal[1]);
        System.out.println(orjinal[3]);
        for (int i = orjinal.length-1; i >=0; i--) {
            System.out.print(i);

        }



    }
}
