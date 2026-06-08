package org.example.Day7_ArrayExample;

import java.util.Arrays;

public class Sorting_Element {
    public static void main(String[] args) {
        int a[]={100,500,300,600,400};
        System.out.println("Before sorting......");
        System.out.println(Arrays.toString(a));  // to print all value of array
        Arrays.sort(a);
        System.out.println("after sorting...");
        System.out.println(Arrays.toString(a));


    }
}
