package day35_ArrayList_part2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class J04_CollectionsUtility {
    public static void main(String[] args) {
        ArrayList<Integer> numbers=new ArrayList<>(Arrays.asList(1,34,5,6,5,7,8,8,9));
        System.out.println((numbers));
        Collections.sort(numbers);
        System.out.println("sıraladıktan sonra="+numbers);
        ArrayList<String>letters=new ArrayList<>(Arrays.asList("A","D","C","G","B"));
        System.out.println(letters);
        Collections.sort(letters);
        System.out.println("sırladıktan sonra="+letters);
        int index=Collections.binarySearch(numbers,8);
        System.out.println(index);
       int max= Collections.max(numbers);
        System.out.println(max);
       int min= Collections.min(numbers);
        System.out.println(min);
        //min ve max topla
        System.out.println(max+min);
        //ya da
        int sumFromIndices = numbers.get(0) + numbers.get(numbers.size() - 1);

        System.out.println("Toplam (İndekslerle): " + sumFromIndices);

      /* Collections.fill(numbers,1000);
        System.out.println(numbers);

       */
       int result= Collections.frequency(numbers,8);
        System.out.println(result);






    }
}
