package org.example.Day9_String_Immutability;

public class StringVsStringbuffer {
    public static void main(String[] args) {
        String s="welcome";
        s.concat("To java");
        System.out.println(s);// the value of variable s will not change will create new variable
        String s1=(s.concat("to java"));
        System.out.println(s1);

        // String buffer--mutable
        StringBuffer str1 = new StringBuffer("Welcome");
        str1.append("To API");
        System.out.println(str1);

        // Stringbuilder
        StringBuilder str2=new StringBuilder("Welcome");
        System.out.println(str2.append("to python"));

    }
}
