package org.example.Day18_ExceptionHandling;

import java.util.Scanner;

public class Exception_Demo {

    public static void main(String[] args) {
        // Example 1
        System.out.println("Program Execution is started......");
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter the input ....");
        int num=sc.nextInt();
        // when we provide num=o it will give arithmatic exception
        // so put this is try block and catch -to handled the exception
        // System.out.println(100/num);

        try
        {
            System.out.println(100/num);
        }
        catch (ArithmeticException e)
        {
            System.out.println("Invalid data ");
        }


        System.out.println("Program Execution is ended ");


    }

}
