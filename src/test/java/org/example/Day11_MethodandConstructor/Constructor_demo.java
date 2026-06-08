package org.example.Day11_MethodandConstructor;

public class Constructor_demo {
    int a,b;
    Constructor_demo(){
        a=12;
        b=20;
    }
    Constructor_demo(int x,int y){
        a=x;
        b=y;
    }
    void sum(){
        System.out.println(a+b);
    }

    public static void main(String[] args) {
        Constructor_demo cd=new Constructor_demo();// default constructor
        Constructor_demo cd1=new Constructor_demo(5,5);//parametrized constructor
        cd.sum();
        cd1.sum();
    }
}
