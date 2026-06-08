package org.example.Day9_String_Immutability;

public class Reverse_String {
    public static void main(String[] args) {
        String s= "Welcome";
        //approach1  length() charat()
        String rev="";
        for(int i=s.length()-1;i>=0;i--)
        {
            System.out.println(s.charAt(i));
            rev=rev+s.charAt(i);
        }
        System.out.println(rev);

        // approach 2
        String s2="shubhangi";
        String rev1="";
        char arr[]=s2.toCharArray();
        for(int i= arr.length-1;i>=0;i--)
        {
         rev1=rev1+ arr[i];
        }
        System.out.println(rev1);

        //approach 3
        //String str1="JAVA";
        StringBuffer name=new StringBuffer("JAVA");
        System.out.println(name.reverse());

        StringBuilder name1=new StringBuilder("Shubha");
        System.out.println(name1.reverse());
    }
}
