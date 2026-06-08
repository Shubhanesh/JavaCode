package org.example.Day19_Casting;

class Parent{
    int a=10;
    void m1(){
        System.out.println(a);
    }
}

class child extends Parent{
    int b=20;
    void m2(){
        System.out.println(b);
    }
}

public class Typecasting_Object {
    public static void main(String[] args) {
        child c=new child();
        c.m2();// child class
        c.m1();//Parent class
        System.out.println(c.a);
        System.out.println(c.b);


        Parent p=new child();//upcasting
        p.m1();// parent class
        System.out.println(p.a);
       // p.m2() it is not accesible


        //Downcasting

        Parent p1=new Parent();
        child c1= (child)p1;
        c1.m1();
        c1.m2();
        System.out.println(c1.a);
        System.out.println(c1.b);
    }
}
