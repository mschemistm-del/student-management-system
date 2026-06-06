package day32_array_part_5;

public class JO4_SameFirstLast {
    /*task: write a method taht accespt 2 arrays and cheks the kengths of the arrays first.
    If lengths are more than 1, prints true,
    If the arrays have the same first element or  they have the same last element.
    ıf the length of the arrays in not more than 1,it prints the "array1 is not valid array" or
     "array2 is not valid array"
     */
    public static void main(String[] args) {
        int[] array1 = {1, 2, 3};
        int[] array2 = {7, 3};
        String result = isSameFirstLast(array1, array2);
        System.out.println(result);
}

    public static String isSameFirstLast(int[] array1, int[] array2) {
        if (array1.length <= 1) {
            return "array1 is not valid array";
        }
        if (array2.length <= 1) {
            return "array2 is not valid array";


        }
        int firstElOfFirstArray = array1[0];
        int lastElOfFirstArray = array1[array1.length - 1];
        int firstElOfSecondArray = array2[0];
        int lastElOfSecondArray = array2[array2.length - 1];
        if (firstElOfFirstArray == firstElOfSecondArray ||
                lastElOfFirstArray == lastElOfSecondArray) {
            return "true";
        } else {
            return "false";
        }
    }
}



