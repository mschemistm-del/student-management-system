package day32_array_part_5;

public class JO1_MajorityElement {
    /* write a method that takes an integer array with size  n return the majoity element
  The majority element is the element that apears more then [n/1] times.
  Assume that the majority  element always exists in the array
  ex:input:[3,2,2] output:3
     */

    public static void main(String[] args) {
        int [] elements={3,2,3,2,2,2,2};
        for (int each:elements);
        int result=majority(elements);
        System.out.println("result="+result);

    }
   public static int majority(int[] elements){
        int major=0;
       for (int each : elements) {
           int numberOfElement=count(elements,each);
           System.out.println(each+"numberOfElement="+numberOfElement);

           if (numberOfElement>elements.length/2){
               major=each;
               break;

           }

       }
       return major;
   }

    public static int count(int[] elements, int each) {
       int sayac=0;
        for (int element : elements) {
            if (element==each){
                sayac++;
            }

        }
        return sayac;


    }


}
