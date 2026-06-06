package day31_array_part_4;

public class J05_LongestPalindrome {
    /*task 4:For each nested for
    Longest palindrome
    Given a string array.Find the longest palindrome string in your array
    Ax: input:["java", "longer word","civic","apple","racecar,"mom","anna"]
    output:racecar
    ex: input:["abc","dna","kevin","joe,"lamp"]
    output:No palindrome
     */

    public static void main(String[] args) {


      String[] input={"java", "longer word","civic","apple","racecar","mom","anna"};
      String maxPalindrome="";
        for (String each : input) {   //tek tek kelimleri al

            if (isPalindrome(each)&&each.length()>maxPalindrome.length()){
                maxPalindrome=each;
                System.out.println(each);
            }

        }
        if (maxPalindrome==""){
            System.out.println("no palindrome");
        }else {
            System.out.println(maxPalindrome);
        }

    }

    private static boolean isPalindrome(String each) {
      StringBuilder stringBuilder=new StringBuilder(each);
      return each.equals(stringBuilder.reverse().toString());



    }
}
