package day50_collections_part2;

import java.util.Stack;

public class J06_StackPracitce {
    public static <str> void main(String[] args) {
        String str="HELLO";
        Stack<Character>letters=new Stack<>();
        for(char c:str.toCharArray()){
            letters.push(c);

        }

    }

    public static void popAll(Stack<Character> letters) {
        while(!letters.isEmpty()){
            System.out.println(letters.pop());
        }
    }

}
