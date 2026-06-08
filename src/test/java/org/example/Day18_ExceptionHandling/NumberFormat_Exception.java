package org.example.Day18_ExceptionHandling;

public class NumberFormat_Exception extends Throwable {
    public static void main(String[] args) {

        String s="10"; // instead of 10.25 if we took string "welcome" it will throus numberformat exception
        String s2="Welcome";//Exception
        int num=Integer.parseInt(s);//use wrapper class
        System.out.println(num);
        System.out.println("Program is completed");
    }
}
