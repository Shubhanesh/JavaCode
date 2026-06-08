package org.example.Day15_MethodOverrriding;

class ABC{
    void m1(int a){
        System.out.println(a);
    }
    void m2(int b){
        System.out.println(b);
    }
}
class XYZ extends ABC{
    void m1(int a){
        System.out.println(a*a);// method overriding
    }

    void m2(int b,int c){
        System.out.println(b+c);//method overloading
    }
}



public class OverLoadingVsOverriding {
    public static void main(String[] args) {


        XYZ xyz = new XYZ();
        xyz.m1(10); // overriding method execute always if we need old implementation need to create object of parent class
        xyz.m2(20);
        xyz.m2(20,20);

    }
}