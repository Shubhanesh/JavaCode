package org.example.Day6_Array;

public class ObjectArray {
    public static void main(String[] args) {
        Object a [] = {10,10.5,"shubha",true,'A'};

       /* for(int i=0;i<a.length;i++){
            System.out.println(a[i]);
        }

        */
        for(Object x:a){
            System.out.println(x);
        }
    }
}
