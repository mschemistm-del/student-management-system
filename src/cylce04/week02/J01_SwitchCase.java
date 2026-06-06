package cylce04.week02;

public class J01_SwitchCase {
    public static void main(String[] args) {
        //if else boolean döner ama switchcase de bu yok
        //soru: if answe =Y ise print install
        //soru: if answe =N ise print Cancel
        //soru: if answe =X ise print Exit
        char ch='Y';
        switch (ch){
            case'Y':
                System.out.println("install");
                break;

        }
        switch (ch){
            case'N':
                System.out.println("Cancel");
                break;

    }
        switch (ch){
            case'X':
                System.out.println("Exit");
                break;
            default:
                System.out.println("invalid obtion");
}

    }}

