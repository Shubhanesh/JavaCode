package org.example.Day7_ArrayExample;

import java.util.Arrays;

public class Sorting_Strings {
    public static void main(String[] args) {
        //char c[]= {'a','y','u','q','b'};
        String c[]={"scott","root","loot","wood","rude"};

        System.out.println("Before sorting--"+ Arrays.toString(c));

        Arrays.sort(c);
        System.out.println("After sorting.." + Arrays.toString(c));
    }
}
