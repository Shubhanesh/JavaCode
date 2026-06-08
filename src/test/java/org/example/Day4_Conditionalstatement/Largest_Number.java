package org.example.Day4_Conditionalstatement;

public class Largest_Number {
    /*
    int a=10,b=20,c=30;
    1) a>b & a>c---a is largest number
    2) b>a & b>c---b is largest number
    3)c>a &  c>b--- c is largest number
     */
    public static void main(String[] args) {
        int a= 10,b=20,c=30;
        if(a>b && a>c)

        {
            System.out.println("a is largest number" +a);
        } else if (b>a && b>c)
        {
            System.out.println("b is largest number" +b);
        }
        else
        {
            System.out.println("c is largest number" +c);
        }

    }
}
