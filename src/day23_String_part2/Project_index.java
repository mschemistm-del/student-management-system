package day23_String_part2;

public class Project_index {
    public static void main(String[] args) {
        String name = "kuki";
        String alfabhed = "abcdefghijklmnopqrstuvwxyz";
        String result = " ";

        for (int i = 0; i < name.length(); i++) {
            char ch = name.charAt(i);//1) Harfi al
            int index = alfabhed.indexOf(ch);  //2) Alfabe içinde yerini bul
            if (i % 2 == 0) {
                result += alfabhed.charAt(index - 1);    // 3️. yeni yer ata

            } else {
                result += alfabhed.charAt(index + 1);

            }

        }
        System.out.println(result); //4) Yeni harfi result’a ekle


    }

}



