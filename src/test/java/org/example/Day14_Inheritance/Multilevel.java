package org.example.Day14_Inheritance;

class A1{
    int a=10;
    int value;

    void display(){
        System.out.println(a);
        System.out.println(value);
    }
}

class B1 extends A1{
    int b=20;
    void show (){
        System.out.println(b);
    }

}
class C extends B1{
    int c=30;

    void extractdataParent(){
        System.out.println(c);
    }
}

public class Multilevel {
    public static void main(String[] args) {
        C cobj=new C();

        cobj.value=300; // we can assign data here as well
        cobj.show();
        cobj.display();
        cobj.extractdataParent();

        System.out.println(cobj.a);
        System.out.println(cobj.b);
        System.out.println(cobj.c);
    }
}
