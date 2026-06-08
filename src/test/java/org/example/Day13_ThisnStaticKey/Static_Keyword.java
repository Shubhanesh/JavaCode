package org.example.Day13_ThisnStaticKey;

public class Static_Keyword {
    static int a=10; //
    int b=20;

    static void m1()  // static method n variable  we can access without creating object
    {
        System.out.println("this is static method ");
    }
    void m2() {
        System.out.println("this is non static variable");
    }

    void m()
    {
        // we access static non static variable n method without any object inside the non static method
        System.out.println(a);
        System.out.println(b);
        m1();
        m2();
    }




    public static void main(String[] args) {
        System.out.println(a);  // without craete object we can access
        m1();
        Static_Keyword sk=new Static_Keyword();
        sk.m2();  // need to create object bcoz non static
        System.out.println(sk.b); // need to create object

        sk.m();



    }
}
