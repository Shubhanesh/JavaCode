package org.example.Day16_Abstraction;



interface Shape
{
    int length=10;//final n static
    int width=20;//final n static

    void circle();//abstract method  // by default access modifier is public

    default void square()
    {
        System.out.println("This is default method......");
    }
    static void rectangle()
    {
        System.out.println("This is rectangle method....");
    }
}

public class InterfaceDemo implements Shape {
// in class bydefault access modifier is default
    int x=10;
    int y=20;

    void triangle()
    {
        System.out.println("This is triangle method");
    }
 public  void circle()
   {
       System.out.println("This is implemetation of abstact method");
   }

    public static void main(String[] args) {

      // InterfaceDemo idobj=new InterfaceDemo(); // object creation of class
        //System.out.println(idobj.x+idobj.y);// can't access through 2nd scenario
       // idobj.circle();
       // idobj.square();
       // idobj.triangle();

       // shape.rectangle();// static method we can directly access from interface
                           // not from class because it is not direct method of class


        //Scenario2  //
       Shape sh=new InterfaceDemo();
        sh.circle();//abstract method
        sh.square();//default method
        Shape.rectangle();// static method

        System.out.println( Shape.length*Shape.width);

    }
}
// with the help of 2 scenario object creation we can't access the method and variable are not the part of interface
  // but only part of class