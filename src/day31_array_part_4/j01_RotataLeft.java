package day31_array_part_4;

import java.util.Arrays;

public class j01_RotataLeft {
    public static void main(String[] args) {
        /*
        task1: write a program that accepsts an array and prints na array with the elements
       " rotated left"
       int [] x= {1,2,3];   //=>[2,3,1] x[0]=x[1]
       int [] x= {12,21,33];   //=>[33,12,21]
       int [] x= {7,0,0];   //=>[0,0,7]
         */
        int [] x= {1,2,3};
        int temp=x[0]; //geçici bir kutu
        for (int i = 0; i < x.length-1; i++) { //3 e kadar yaz ama 0 dan değil bir sonradan başla
            x[i]=x[i+1];
            System.out.println(Arrays.toString(x));


        }
        x[x.length-1]=temp;                      //bir sonrskine de sakladığın temp tekini yaz
        System.out.println(Arrays.toString(x));


    }




}
