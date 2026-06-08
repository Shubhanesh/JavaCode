package org.example.Day16_Abstraction;
// Multiple inheritance

public class Interface_Implements extends C2 implements I1,I2 //hybrid interface
{

    public void m1(){
        System.out.println(x);
    }
    public void m2(){
        System.out.println(y);
    }



    public static void main(String[] args) {

        Interface_Implements iobj=new Interface_Implements();
        iobj.m1();
        iobj.m2();
        iobj.m3();
    }
}
