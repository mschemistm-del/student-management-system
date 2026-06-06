package day31_array_part_4;

public class J02_CountStrings {
    public static void main(String[] args) {
/*task: Write a program that accepts String array. Count how many names have the same first and
last letter
input: "Anna","mike","Aliya","Muhtar","Remus","Mehmet","Asya","Donald"
Output:4
 */
        String[] array = {"Anna", "mike", "Aliya", "Muhtar", "Remus", "Mehmet", "Asya", "Donald"};
        int sayaç = 0;
        for (String each : array) {
           /* if (each.charAt(0) == each.toUpperCase().charAt(each.length() - 1)) ;
            sayaç++;

        }
        System.out.println("sayaç="+sayaç);

            */
     String ilk=""+each.charAt(0);
     String son=""+each.charAt(each.length()-1);
            System.out.println(each.substring(each.length()-1));
            each.split("");
     if (ilk.equalsIgnoreCase(son));
     sayaç++;

        }
        System.out.println(sayaç);
    }

}


