package org.example.Day9_String_Immutability;

public class String_comparision {
    public static void main(String[] args) {
        // case1
      /*  String s1="welcome";
        String s2="welcome";
        System.out.println(s1==s2);
        System.out.println(s1.equals(s2));

        */
        //Case2
       /* String s1=new String("welcome");
        String s2=new String("welcome");
        System.out.println(s1==s2);// it will compare object
        System.out.println(s1.equals(s2));// it will compare value of object

        */
        //Case 3
        /*String s1="welcome";
        String s2=new String("welcome");
        System.out.println(s1==s2);// it will compare object
        System.out.println(s1.equals(s2));// it will compare value of object

         */
        // Case 4

        String s1="abc";
        String s2= new String("abc");
        System.out.println(s1==s2);// false
        System.out.println(s1.equals(s2));//true
        String s3=s2;
        System.out.println(s3==s2);//true
        System.out.println(s2.equals(s3));//true
        System.out.println(s1.equals(s3));//true
        System.out.println(s1==s3);//false




    }
}
