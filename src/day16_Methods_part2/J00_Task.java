package day16_Methods_part2;

public class J00_Task {
    public static void main(String[] args) {
        //ev yapımı
        System.out.println("    *    ");
        System.out.println("   * *   ");
        System.out.println("  *   *  ");
        System.out.println(" *     * ");
        System.out.println("*********");

        System.out.println("*********");
        System.out.println(" *     * ");
        System.out.println(" *     * ");
        System.out.println("*********");

        System.out.println("*********");
        System.out.println(" *     * ");
        System.out.println(" *     * ");
        System.out.println("*********");
     drawRoof();
     drawStorey();

         drawStorey();

        drawMultipleStorey(3);

    }

    private static void drawMultipleStorey(int numberOfStorey) {
        for (int i = 0; i <=numberOfStorey; i++) {
            drawStorey();

        }


    }

    public static void drawStorey(){
        System.out.println("*********");
        System.out.println(" *     * ");
        System.out.println(" *     * ");
        System.out.println("*********");

    }
    public static void drawRoof(){
        System.out.println("    *    ");
        System.out.println("   * *   ");
        System.out.println("  *   *  ");
        System.out.println(" *     * ");
        System.out.println("*********");

    }

}
