package homeworks.hw04_stack;

import java.util.Stack;

public class Task1 {
    public static void main(String[] args) {
        //ÖDEV; VERİLEN BİR STRİNG PARANTEZLER İÇERİYOR.Açılanparantezler ayı türden kapınıyor mu?
        //açılan parantezler doğru sırada kapatılmalı
        String expression = "{()}";
        boolean result = areBracketsBalanced(expression);
        System.out.println("result = " + result);

    }

    private static boolean areBracketsBalanced(String expression) {
        Stack<Character> stack = new Stack<>();
        for (int i = 0; i < expression.length(); i++) {
            char current = expression.charAt(i);
            if (current == '(' || current == '[' || current == '{') {
                stack.push((current));

            } else if (current == ')' || current == ']' || current == '}') {
                if (stack.empty()) {
                    return false;
                }
                Character lastOpenedBracket = stack.pop();
                if (lastOpenedBracket == '(' && current != ')' ||
                        lastOpenedBracket == '[' && current != ']' ||
                        lastOpenedBracket == '{' && current != '}')
                    {
                        return false;
                    }


                }


            }

            return stack.empty();
        }


    }


