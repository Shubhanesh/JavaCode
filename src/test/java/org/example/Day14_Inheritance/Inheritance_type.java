package org.example.Day14_Inheritance;
class A{
    int a=10;
    void display(){
        System.out.println(a);
    }

}

class B extends A
{
    int b=20;
    void show(){
        System.out.println(b);
    }
}




public class Inheritance_type {
    public static void main(String[] args) {
        B b=new B();
        System.out.println(b.a);
        System.out.println(b.b);
        b.show();
        b.display();
    }

}
