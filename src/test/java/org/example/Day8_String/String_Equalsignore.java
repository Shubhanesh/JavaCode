package org.example.Day8_String;

public class String_Equalsignore {
    public static void main(String[] args) {
        String s1="welcome";
        String s2="welcome";
        String s3=new String("welcome");

        System.out.println(s1==s2);// compare the object ref of string
        System.out.println(s1==s3);//false
        System.out.println(s1=s2=s3);
        System.out.println(s1.equals(s3));//true content is same
        System.out.println(s1.equals(s2));//compare the actual content of string
        System.out.println(s1.equals("Welcome"));
        System.out.println(s1.equalsIgnoreCase("Welcome"));

        String s= "Welcome  to selenium batch 2024 ";
        System.out.println(s.replace('e','a'));
        System.out.println(s.replace("selenium","API"));
    }
}
