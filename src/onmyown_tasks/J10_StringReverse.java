package onmyown_tasks;

import com.sun.tools.javac.util.Names;

public class J10_StringReverse {
    /*Write a program that creates a String array and stores the names of your
    classmates. Then it should reverse each student’s name and print them in
    separate lines.

     */
    public static void main(String[] args) {

        String [] members={"Ayşe","Bahar","Münevver","Lütfi"};
        System.out.println(".....reversed members name.....");
        for (int i = 0; i < members.length; i++) {
            StringBuilder sb= new StringBuilder(members[i]);
            sb.reverse();
            System.out.println(sb.toString());


        }


    }
}
