package day24_String_part2;

public class J05_LastWord {
    public static void main(String[] args) {
        String sentence="Ali ata bak";
        int lastSpace=sentence.lastIndexOf((" ")); //sondan gel ilk boşluğu bul
        String lastWord=sentence.substring(lastSpace+1);
        System.out.println("son kelime="+lastWord);



    }
}
