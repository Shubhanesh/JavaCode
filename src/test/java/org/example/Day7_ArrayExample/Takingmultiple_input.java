package org.example.Day7_ArrayExample;

import java.util.Scanner;

public class Takingmultiple_input {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
       /* System.out.println("enter first number");
        int num1=sc.nextInt();
        System.out.println("Enter second number");
        int num2=sc.nextInt();
        System.out.println("addition of 2 number:" +(num1+num2));

        */
        System.out.println("Enter you name ");
        String name= sc.next();
        System.out.println(name);

        System.out.println("enter you age");
        int age= sc.nextInt();
        System.out.println(age);

        System.out.println("enter unknown value");
        Object value= sc.next();
        System.out.println(value);

    }
}
