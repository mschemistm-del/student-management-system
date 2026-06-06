package day32_array_part_5;

public class JO3_FirstOrLastSix {
    /* task:write a method taht accept an array and return true if 6 appears as either the first or
    last element inthe array. Assume that the array's  is 1 or more
    input:{1,2,3,6} output true

     */


    public static void main(String[] args) {
        int[] input={1,2,6};
        boolean result= isFirstOrLastSix(input);// sonucu ne tür istediğimi yazmaliyım
        System.out.println(result); //return dan sonra yazmamalısın, return döndürür sadece

    }

    public static boolean isFirstOrLastSix(int[] input) {
     /* boolean sonuç=input[0]==6||input[input.length-1]==6; //input[]demek arraydeki ilk sayı demek
                                                               // 0 ilk sayı input.length-1 son sayı
      return sonuç;

      */
      return input[0]==6||input[input.length-1]==6;


    }

}
