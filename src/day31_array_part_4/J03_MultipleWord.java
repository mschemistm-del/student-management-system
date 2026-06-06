package day31_array_part_4;

public class J03_MultipleWord {
    /* task: write a program that accepts strinngs and prints multile words
    in he string
    "knife,wooden spoons, plates, cups,forks,pan,pot,trash can,fridege, dish water"
    out put: wooden spoons
    trash can
    dish washer
     */
    public static void main(String[] args) {
        String words="knife, wooden spoons, plates, cups, forks, pan, pot, trash can, fridge, dish water";
        String [] wordArray=words.split(", ");
        //bir boşluk olanı iki kelime kanul et

        for (String each : wordArray) {
         //1.çözüm
            if (each.contains(" "));
            System.out.println(each);

        if (each.split(" ").length>1){
            System.out.println(each); // 2. çözüm
        }
        }









    }



}
