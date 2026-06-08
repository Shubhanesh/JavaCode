package org.example.Day17_Wrapperclass;

public class Dataconversion {
    public static void main(String[] args) {
        //String => Integer

        String s="wlecome";//this we can't convert
        String s1="10";
        String s2="20";
        System.out.println(s1+s2);// w/o wrapper class it will do concantination not addition
        System.out.println(Integer.parseInt(s1)+Integer.parseInt(s2));//wrapper class

        // String => double
        String s3="10.5";
        String s4="20.67";
        System.out.println(Double.parseDouble(s3)+Double.parseDouble(s4));

        // String => Boolean
        String S5="True";//Other than true if we pass anything result will false
        System.out.println(Boolean.parseBoolean(S5));

    }
}
