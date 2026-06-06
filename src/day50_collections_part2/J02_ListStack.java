package day50_collections_part2;

import java.util.Stack;

public class J02_ListStack {

    public static void main(String[] args) {
        //CTRL-Z en son yaptığını geri alıyor ya onun gibi
        Stack<Integer>stack=new Stack<>();
        stack.push(1);
        stack.push(2);
        stack.push(3);
        System.out.println(stack.peek());//en üsttekini getirir
        System.out.println(stack.peek());//en üsttekini getirir,sileden isnictmeden
        System.out.println(stack.pop());//en üsttekini getirir ama silerek
        System.out.println(stack.pop());//artık en üstte 2 var.
        System.out.println(stack.pop());//artık en üstte 1  var.

        System.out.println(stack.pop());//kalmayınca EmptyStackExheption verdi







    }
}
