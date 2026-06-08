package org.example.Day15_MethodOverrriding;
class Test1{
    final void m1(){
        System.out.println("This is m method from Test1");
    }
}
class Test2 extends Test1{
  //  void m1() // incorrect because m1 is final method we cant override
    {
        System.out.println("This is m method from Test2");
    }
}

public class Final_Method {
    public static void main(String[] args) {

    }

}
