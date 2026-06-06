package onmyown_tasks;

public class task_comparable {

    public static <T extends Comparable<T>> T findMax(T[] array) {
        //             ^__ tanımlama              ^__ dönüş tipi
// Comparable olmayan tip → HATA
// Comparable olan tipler → Integer, String, Double ✓

        T max = array[0];
        for (int i = 1; i < array.length; i++) {
            if (array[i].compareTo(max) > 0) {
                max = array[i];
            }
        }
        return max;

    }
    public static <T extends Comparable<T>> T max(T x, T y) {
        return x.compareTo(y) > 0 ? x : y;
    }

    public static void main(String[] args) {
        // Integer karşılaştırma
        System.out.println(max(3, 7));           // 7

        // Double karşılaştırma
        System.out.println(max(4.5, 2.1));       // 4.5
        Integer[] intArray = {3, 7, 1, 9, 4};
        System.out.println(findMax(intArray)); // 9

        String[] strArray = {"apple", "cherry", "date", "banana"};
        System.out.println(findMax(strArray)); // date
        //String karşılaştırması alfabetik sıraya göre yapılır,
        // bu yüzden "date" en büyük çıkar (d > c > b > a).

        Double[] dblArray = {2.5, 1.8, 3.2, 2.1, 2.9};
        System.out.println(findMax(dblArray)); // 3.2
    }

    }

