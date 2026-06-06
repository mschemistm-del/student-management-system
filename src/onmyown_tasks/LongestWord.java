package onmyown_tasks;

public class LongestWord {
    public static void main(String[] args) {
        String[] words={"lema","hüzme","nur","pırıltı"};
                //ilk elemanı başlangıç değeri olarak al
        String longest=words[0];
        //her kelimeyi mevcut en uzunla karşılaştır
        for (String word:words){
            if (word.length()>longest.length()){
                longest=word;

            }
        }
        System.out.println("longest word = " + longest);


    }

}
