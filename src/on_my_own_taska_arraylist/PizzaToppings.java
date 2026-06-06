package on_my_own_taska_arraylist;

public class PizzaToppings {
    public static void main(String[] args) {
        //2d pizza array creating
        String[][] pizza2D = {
                {"peynirli", "zeytinl"},
                {"soğanlı", "kaşarli", "domatesli"},
                {"sucuklu", "salamlı", "otlu"},
                {"mısırlı", "salçalı", "brokolili", "yağlı"}
        };
        //-------------for each loop--------------
        System.out.println("==========for each loop=========");
        int rowIndex = 0;
        for (String[] row : pizza2D) {
            System.out.println("row-" + rowIndex + "toppings:");
            for (String topping : row) {
                System.out.println(topping + " ");

            }
            System.out.println("row.length = " + row.length);
            rowIndex++;
        }
        System.out.println();
        //-------------for each loop--------------
        System.out.print("==========for iterator loop=========");
        for (int i = 0; i < pizza2D.length; i++) {
            System.out.print("row-" + i + "toppings:");
            for (int j = 0; j < pizza2D[i].length; j++) {
                System.out.print("pizza2D[i][j] = " + pizza2D[i][j] + " ");
            }
            System.out.print(" | Number of toppings:" + pizza2D[i].length);


        }
    }
}
