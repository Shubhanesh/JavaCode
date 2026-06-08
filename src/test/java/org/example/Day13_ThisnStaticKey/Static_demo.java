package org.example.Day13_ThisnStaticKey;

public class Static_demo {

    static int a=10; //
    int b=20;

    static void m1()  // static method n variable  we can access without creating object
    {
        System.out.println("this is static method ");
    }
    void m2() {
        System.out.println("this is non static variable");
    }
}
