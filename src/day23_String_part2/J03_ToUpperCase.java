package day23_String_part2;

public class J03_ToUpperCase {
    public static void main(String[] args) {

        String word="erik";
        word= word.toUpperCase();
        String result=" ";
        //kelime havuzu gibi
        switch (word){
            case "ELMA":
                result=word.toUpperCase();
                break;
            case "ERİK":
                result=word.toUpperCase();
                break;
            default:
                result="böyle bir kelime yok";


        }
        System.out.println(result);
    //immutable= değiştirilemez, üzerine atama yapmadığın sürece


    }








}
