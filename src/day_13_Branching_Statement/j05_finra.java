package day_13_Branching_Statement;

public class j05_finra {
    public static void main(String[] args) {
        //  sayı 3in katıysa fin yaz,5in katıysa ra, herikisinin katısysa finra yaz
        //bir tane int al
        //sonra başlangıç noktası al
        //sonra while döngüsü yaz

        int start = 10;
        int end = 24;
        while (start <= end) {
            if (start % 3 == 0 && start % 5 == 0) {
                System.out.println(start + "finra");

            } else if (start % 3 == 0) {
                System.out.println(start + " "+ "fin");
            } else if (start % 5 == 0) {
                System.out.println(start+ "ra");
            } else {
                System.out.println(start + "start");

            }

        start++;
        }


    }}
