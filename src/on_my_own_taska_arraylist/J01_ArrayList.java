package on_my_own_taska_arraylist;

import java.util.ArrayList;
import java.util.Collections;

public class J01_ArrayList {
    public static void main(String[] args) {
        //Write a program that has the menu options as shown on the screen.



 //0 - Menu
        // 1. Liste Oluşturma
        ArrayList<String> shoppingList = new ArrayList<>();

        // 2. Ekleme (add)
        shoppingList.add("Apples");
        shoppingList.add("chees");
        shoppingList.add("egg");
        shoppingList.add("milk");
        shoppingList.add("bread");
        System.out.println(shoppingList);

        /*To print the list of grocery items.
        2 - To add a new item to the grocery list.
        3 - To modify an item in the grocery list.

         */
        shoppingList.set(3,"free oil milk");
        System.out.println(shoppingList);
        shoppingList.remove(4);
        System.out.println(shoppingList);
        Collections.sort(shoppingList);
        System.out.println(shoppingList);
        ArrayList<String> list2=new ArrayList<>();

        for (int i = 0; i < 10; i++) list2.add("X");{
            Collections.fill(list2,"lemon");
            System.out.println(list2);

        }

        /*

 // To remove an item from the grocery list.

         */
 /*

 5 - To search an item in the grocery list.
 6 - Quit
Enter your choice:

         */
    }
}
