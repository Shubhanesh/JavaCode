package org.example.Day4_Conditionalstatement;

public class Multiplecondition {
    public static void main(String[] args) {
        int number=12;

        if(number>0)
        {
            System.out.println("positive number");
        } else if (number<0) {
            System.out.println("negative number");

        }
        else{
            System.out.println("number is zero");
        }
    }
}
