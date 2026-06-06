package onmyown_tasks;

import java.util.Scanner;

public class LongestWordInput {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.println("kaç kelime gireceksiniz");
        int count=scanner.nextInt();
        scanner.nextLine();
        String[] words=new String[count];
        for (int i = 0; i <count ; i++) {
            System.out.print("kelime"+(i+1)+":");
            words[i]=scanner.nextLine();

        }

        //en uzun kelimeyi bul
        String longest=words[0];
        for (String word:words){
            if (word.length()>longest.length()){
                longest=word;

            }
        }
        System.out.println("longest word = " + longest);
        scanner.close();
    }
}
