package onmyown_tasks;

import java.util.Arrays;

import static day29_array_part2.J03_ReverseArray.reverseArray;

public class J09_Reverse {
    public static void main(String[] args) {
        int[] numbers={1,2,3,4,5};
        int[] result=reverseArray(numbers);
        System.out.println(Arrays.toString(result));

    }
}
