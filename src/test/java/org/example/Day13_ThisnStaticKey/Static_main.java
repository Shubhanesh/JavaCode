package org.example.Day13_ThisnStaticKey;

public class Static_main {
    public static void main(String[] args) {
        //In a separate class with main method, we need to
        // explicitly specify the class name to access static variables and methods.


        System.out.println(Static_demo.a);
        Static_demo.m1();
        Static_Keyword sk=new Static_Keyword();
        sk.m2();
        sk.m();
    }
}
