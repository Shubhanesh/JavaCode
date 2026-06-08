package org.example;

public class Variables {
    public static void main(String[] args) {
        int a;// declaration
        a=100;// assignment
        int b = 100; // declaration+assignment

        //Approach 1 // used when different data type
        int a1=100;
        int b1=200;
        int c1=300;

        //Approach 2

        int a2,b2,c2; // used when same data type

        a2=100;
        b2=300;
        c2=300;

        // Approach 3

        int a3=20,b3=20,c3=40;  // used when same data type

        System.out.println("The value of a3 is :" +a3);
        System.out.println("The value of b3 is :" + b3);
        System.out.println("The value of c3 is :" + c3);
       // System.out.println("The value of a3,b3,c3,is :" +""+a3+""+b3+ ""+c3);
        System.out.println(a3+ " " +b3+ " "+c3);





    }
}
