package org.example.Day6_Array;

public class SingleDimensionarray {
    public static void main(String[] args) {
        // 1st approach

       /* int a[]= new int[5];
        a[0]=100;
        a[1]=10;
        a[2]=120;
        a[3]=125;
        a[4]=200;
        a[5]=300;

        */


        // 2nd approach
        int a1[]= {10,20,30,40,49};

        // find lenght of array
        System.out.println(a1.length);
        System.out.println(a1[0]);
        // read all data using loops
       /* for(int i=0;i<a1.length;i++)
        {
            System.out.println(a1[i]);
        }

        */
        // enhanced for loop
        for(int x:a1){
            System.out.println(x);
        }

    }


}
