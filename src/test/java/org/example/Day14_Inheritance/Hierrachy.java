package org.example.Day14_Inheritance;

class Parent{
    void display(int a){
        System.out.println(a);

    }
}

class Child1 extends Parent{
    void show (int b){
        System.out.println(b);
    }
}
class Child2 extends Parent{

    void print(int c){
        System.out.println(c);
    }


}
public class Hierrachy {
    public static void main(String[] args) {
        Child1 ch1=new Child1();
        ch1.show(200);
        ch1.display(250);


        Child2 ch=new Child2();
        ch.print(300);
        ch.display(400);

    }
}
