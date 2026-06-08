package org.example.Day17_Wrapperclass;

public class DataConversion_2 {
    public static void main(String[] args) {
        // int ,double,char,boolean => String
        int a=10;
        Double d=12.23;
        char c='A';
        Boolean b=true;

        String s=String.valueOf(a);
        System.out.println(s);
        System.out.println(String.valueOf(a));

        s=String.valueOf(c);
        System.out.println(c);

        s=String.valueOf(d);
        System.out.println(s);

        s=String.valueOf(b);
        System.out.println(s);
    }
}
