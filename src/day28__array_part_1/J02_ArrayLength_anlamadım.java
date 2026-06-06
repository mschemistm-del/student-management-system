package day28__array_part_1;

public class J02_ArrayLength_anlamadım {

    public static void main(String[] args) {

       int[] numbers={1,2,5,7,8,0,9,3};
       int numberOfElement=numbers.length;
       int lastIndex=numberOfElement-1;
        System.out.println(numberOfElement);
        //System.out.println(numbers[lastIndex]);
        for (int i = 0; i < numbers.length; i++) {
            System.out.println(i);

        }




    }
}
