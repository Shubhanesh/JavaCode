package org.example.Day7_ArrayExample;

import java.util.Arrays;
import java.util.Scanner;

public class TakingDatainto_Array {
    public static void main(String[] args) {

        int a[]=new int[5];
        Scanner sc=new Scanner(System.in);

        for(int i=0;i<a.length;i++)
        {
            System.out.println("enter value of position" +i+ " :");
            a[i]= sc.nextInt();

        }
        System.out.println("Printing array element...");
        System.out.println(Arrays.toString(a));
    }
}
