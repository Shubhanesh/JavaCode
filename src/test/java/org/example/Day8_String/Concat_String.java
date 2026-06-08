package org.example.Day8_String;

public class Concat_String {
    public static void main(String[] args) {
        String s1="welcome";
        String s2="Home";
        String s3="ganu";
        System.out.println(s1.concat(s2));
        System.out.println(s1.concat(s2).concat(s3));
        System.out.println(s1.concat(s2+s3));
        System.out.println("welcome".concat("Home").concat(s3));

    }
}
