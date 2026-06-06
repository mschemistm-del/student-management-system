package cycle_03.week_02;

public class J03_PrintMonthName {
    public static void main(String[] args) {
        int number = 3
                ;


        String mounth = getMonthName(number);

        System.out.println(mounth);


    }

    public static String getMonthName(int number) {
        switch (number) {
            case 1:
                return ("January");

            case 2:
                return ("February");
            case 3:
                return ("march");
            case 4:
                return ("april");


        }


        return "invalid month";
    }
}
