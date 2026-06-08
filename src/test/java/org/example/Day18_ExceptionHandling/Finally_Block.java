package org.example.Day18_ExceptionHandling;

import java.nio.channels.ScatteringByteChannel;

public class Finally_Block {
    public static void main(String[] args) {
        // Case 1: Exception occured Catch block handled => finally block execute

        System.out.println("Program started.....");


        String s = null;

        try {
            System.out.println(s.length());

        } catch (NullPointerException e) {
            System.out.println("Catch block handled the exception ");

        } finally {
            System.out.println("Entered in finaly block ");
        }

        // Case 2: Exception occured Catch block not handled => finally block execute

       /* String s2=null;
        try
        {
            System.out.println(s2.length());
        }
        catch(ArithmeticException e)
        {
            System.out.println("Catch block not handled the exception");
        }
        finally {
            System.out.println("finally block always executed");
        }

        */

        //Case 3 Exception does not occured catch block ignored => finally block executed

        String s3="welcome ";

        try
        {
            System.out.println(s3.length());
        }
        catch(NullPointerException e)
        {
            System.out.println("Exception not occured catch block should not executed");
        }
        finally {
            System.out.println("finally block always executed one more time");
        }
    }
}