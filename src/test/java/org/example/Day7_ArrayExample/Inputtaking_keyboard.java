package org.example.Day7_ArrayExample;

import java.util.Scanner;

public class Inputtaking_keyboard {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter number");
        int num= sc.nextInt();
        System.out.println(num);

        System.out.println("enter decimal number");

        double dnum=sc.nextDouble();
        System.out.println(dnum);

        System.out.println("enter your city");
        String city=sc.next();
        System.out.println("my city" + city);
    }
}
