package org.example.Day8_String;
// substring-extract substring from main string
//starting index-0
//ending index starting with 1 or starting index+1

import java.util.Arrays;

public class Substring {
    public static void main(String[] args) {
        String s="welcome";
        System.out.println(s.substring(0,1));
        System.out.println(s.substring(3,6));

        // Touppercase
        String s1="Welcome";
        System.out.println(s1.toUpperCase());
        System.out.println(s1.toLowerCase());

        //Split
       String s2="abc@gmail.com";
       String a[]= s2.split("@");
        System.out.println(a[0]);
        System.out.println(a[1]);
        System.out.println(Arrays.toString(a));

        String s3="$10,20,12";
        System.out.println(s3.replace("$"," ").replace(",",""));


        String s4="abc,xyz,123@pqr";
        String a1[] =s4.split(",");
        System.out.println(Arrays.toString(a1));
        String a2[]=a1[1].split("@");
        System.out.println(Arrays.toString(a2));

        String s5="abc  123 pqr";
        String arr[]= s5.split(" ");
        System.out.println(Arrays.toString(arr));

        String name= "John sharma";
        System.out.println(name.replace('J','j').contains("john"));
        //System.out.println(name.replace("J","j"));

    }
}
