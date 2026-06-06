package onmyown_tasks;

public class JO7_CarFinder {
    /*write a cod about a car array that holds 6 car names inside and check if your array contains the
    the car name "Honda";
    if it is , print " in this array, Honda is found".Otherwise , print "In this array,Honda is not found"
     */
    public static void main(String[] args) {
        String[] cars = {"hjonda", "Toyota", "murat", "bmw"};
        boolean found=false;
        for (String car:cars)
        if (car.equalsIgnoreCase("Honda")) {
            found = true;
            break;
        }
            if (found){

                System.out.println("in this array, Honda is found");


        }else {
            System.out.println("In this array,Honda is not found");
        }
        }
        }

