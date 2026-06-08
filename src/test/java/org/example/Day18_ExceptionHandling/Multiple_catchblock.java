package org.example.Day18_ExceptionHandling;

public class Multiple_catchblock {
    public static void main(String[] args) {
        System.out.println("Program exeution is started...");
        String s=null;
        try {
            System.out.println(s.length());
        }
        /*catch (ArithmeticException e)
        {
            System.out.println("Handled Exception...");
            System.out.println(e.getMessage());
        }
        catch (NullPointerException e)
        {
            System.out.println("Handled Exception...");
            System.out.println(e.getMessage());

        }

         */
        catch (Exception e) // instead of writing multiple catch it can handled all type of exception
        {
            System.out.println("Handled Exception...");
            System.out.println(e.getMessage());
        }

        System.out.println("Program finished...");

    }
}
