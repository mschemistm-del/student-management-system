package cycle_03.week_02;

public class J01_DecideDay {
    public static void main(String[] args) {
        /*
        kullanıcı bir güne ait sayı girecek
        1.pazartesi
        2.salı

        5.cuma
        1- ile 5 arasında ise ----->weekday
        6 ve 7 için ise--------> weekend,7 den büyükse invaid day
         */
     int day=5;
printDayType(day);









    }

    public static void printDayType(int day) {
        if(day>=1 && day<=5){
            System.out.println("weekday");
        } else if (day>6&& day<=7) {
            System.out.println("weekend");

        }


    }

    public static void printDayType2(int day) {
        switch (day){
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                System.out.println("weekday");
                break;
            case 6:
            case 7:
                System.out.println("weekend");
                break;
            default:
                System.out.println("invalid day");
        }

    }

}
