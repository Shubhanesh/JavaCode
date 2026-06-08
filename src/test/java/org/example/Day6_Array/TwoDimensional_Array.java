package org.example.Day6_Array;

public class TwoDimensional_Array {
    public static void main(String[] args) {
        // Declaration
        //approach 1
      /*  int a[][]=new int[3][2];

        a[0][0]=100;
        a[0][1]=150;


        a[1][0]=200;
        a[1][1]=250;

        a[2][0]=300;
        a[2][1]=350;

       */
        // Approach 2
        int a1[][]= { {100,150},
                      { 200,250},
                      {300,350}
                    };
        //find the size of array
        System.out.println("lenght of rows" + a1.length);
        System.out.println("length of coloumn" +a1[0].length);

        //read the single value from array
        System.out.println(a1[0][0]);

        //read all value
        /*for(int r=0;r<=2;r++)
        {
            for(int c=0;c<=1;c++)
            {
                System.out.println(a1 [r][c] + " ");
            }

        }


         */
        // enhance for loop
        for(int arr[]:a1)
        {
            for(int x:arr)
            {
                System.out.println(x+ "  ");

            }
            System.out.println();
        }

    }
}
