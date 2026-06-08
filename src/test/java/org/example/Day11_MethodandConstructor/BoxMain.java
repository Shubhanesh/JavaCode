package org.example.Day11_MethodandConstructor;

public class BoxMain {
    public static void main(String[] args) {
        Box bx = new Box();
        bx.volumn();
        Box b = new Box(10.20, 10.2, 5.3) ;
        System.out.println(b.volumn());

        Box b1=new Box(2.5);
        System.out.println(b1.volumn());


    }
}

