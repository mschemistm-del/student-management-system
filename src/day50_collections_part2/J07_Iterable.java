package day50_collections_part2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class J07_Iterable {
    public static void main(String[] args) {

        List<Integer> numbers=new ArrayList(Arrays.asList(1,2,3,4,34,34,12));
        for (int i = 0; i < numbers.size(); i++) {
            numbers.remove(i);//remove if ile kullanımı çok tavsiye edilmez
            Iterator<Integer> it=numbers.iterator();
            while (it.hasNext()){  //for kullanmadan, indexten bağımsız sırayla alo
                if (it.next()<20){
                    it.remove();
                    System.out.println(numbers);
                }
            }

        }


    }
}
