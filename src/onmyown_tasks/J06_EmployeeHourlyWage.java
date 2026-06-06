package onmyown_tasks;

import java.util.Scanner;

public class J06_EmployeeHourlyWage {
    /*write a Java program to store the weekly hours of 5 employees who all make the
    same hourly wage. Get the hours worked by each employee and store them in an
    array. Calculate and display each employee’s weekly gross pay
Enter Employee #1 working hours: 40
Enter Employee #2 working hours: 39
Enter Employee #3 working hours: 37
Enter Employee #4 working hours: 40
Enter Employee #5 working hours: 40
Enter the hourly rate for each employee: 1
Employee #1: $ 640.0
Employee #2: $ 624.0
Employee #3: $ 592.0

     */
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
      //şimdi 5 işçilik çalışma saatleri için boş kutular hazırlayalım
        int[] workingHours=new int[5];
        //çalışma saatlerini döngü yapalım
        for (int i = 0; i < workingHours.length; i++) {
            System.out.println("employee #"+(i+1)+ "Enter your working hours: ");
           workingHours[i]=input.nextInt();
        }
        System.out.println("Enter price of working hours : ");
        double price= input.nextDouble();
        System.out.println("\n------List Of Wages....../");
        for (int i = 0; i < workingHours.length; i++) {
            double wages=workingHours[i]*price;
            System.out.println(wages);

        }



    }
}
