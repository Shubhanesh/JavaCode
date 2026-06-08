package org.example.Day11_MethodandConstructor;

public class Overloading_Mainmethod {
    void main(int x)
    {
        System.out.println(x);
    }

    void main(int x ,int y){
        System.out.println(x+y);
    }

    void main(String s1,String s2)
    {
        System.out.println(s1+s2);
    }





    public static void main(String[] args)
    {
     Overloading_Mainmethod mv=new Overloading_Mainmethod();
     mv.main(32);
     mv.main(5,6);
     mv.main("Welcome"," To java");
    }

}
