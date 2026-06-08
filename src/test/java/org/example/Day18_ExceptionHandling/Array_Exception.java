package org.example.Day18_ExceptionHandling;

import java.util.Scanner;

public class Array_Exception {
    public static void main(String[] args) {

        System.out.println("Program execution started");
        Scanner sc =new Scanner(System.in);

        int a[]=new int[5];
        // when we entered the position 5 it will show arreay index 5 out of bound exception

        System.out.println("Enter the position(0-4) ");
        int pos= sc.nextInt();

        System.out.println("Enter the value ");
        int value=sc.nextInt();
        a[pos]=value;
        System.out.println(a[pos]);


    }
}
