package org.example.Practice;

public class A {
    public static void main(String[] args) {
        int a=10;
        int b=5;
        a = a + b; // a becomes 15
        b = a - b; // b becomes 10
        a = a - b; // a becomes 5
        System.out.println("The value of a:"+a+" ,b:" +b);
    }
}
