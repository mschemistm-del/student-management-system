package onmyown_tasks;

import java.util.Arrays;

public class j01_array1 {
    public static void main(String[] args) {

        int a = 6;

        String result = "";
        switch (a){
            case 1:
                result="pazartesi";
            break;

            case 2:
                result="salı";
                break;

            case 3:
                result="çarşamba";
                break;

            case 4:
                result="perşembe";
                break;

            case 5:
                result="cuma";
                break;
            case 6:
                result="hafta sonu";
                break;
            case 7:
                result="hafta sonu";
                break;
            default:
                result="geçersiz";
                break;
        }
        System.out.println(result);
        }

        }

