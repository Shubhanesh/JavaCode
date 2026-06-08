package org.example.Day8_String;

public class Trim_String {
    public static void main(String[] args) {
        String s="   Welcome  ";
        System.out.println(s);
        System.out.println("Before trimming.." +s.length());
        System.out.println(s.trim());
        System.out.println("after trimming..." +s.trim().length());
    }
}
