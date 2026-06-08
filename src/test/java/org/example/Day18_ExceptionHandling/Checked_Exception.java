package org.example.Day18_ExceptionHandling;

public class Checked_Exception {
    public static void main(String[] args) {

        System.out.println("Program started......");
         //  Thread.sleep(5000);  w/o try ctach it is showing exception
        try
        {
            Thread.sleep(5000);
        }
        catch (InterruptedException e)
        {
            System.out.println();
        }

        System.out.println("Program ended.....");
    }
}
