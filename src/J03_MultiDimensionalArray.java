import java.util.Arrays;

public class J03_MultiDimensionalArray {
    public static void main(String[] args) {

        /*task;depertmanları oluştur(içinde insanlar var)
        şirketi oluştur(içinde departmanlar var)
        holding oluştur(içinde şirketler var)
         */
      String [] firstDepartman={"a","b","c"} ;
      String [] secondDepartman={"d","e","f"} ;
      String [] [] firstCompany={firstDepartman,secondDepartman} ;

        String [] thirdDepartman={"a","b","c"} ;
        String [] fourthDepartman={"a","b","c"} ;
        String [] [] secondCompany={thirdDepartman,fourthDepartman} ;
        String[][][]firstHolding={firstCompany,secondCompany};
        System.out.println("firstHolding[0][0][1] = " + firstHolding[0][0][0]);
        System.out.println("Arrays.deepToString(firstHolding) = " + Arrays.deepToString(firstHolding));

    }
}
