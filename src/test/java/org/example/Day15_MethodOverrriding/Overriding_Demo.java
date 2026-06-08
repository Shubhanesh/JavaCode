package org.example.Day15_MethodOverrriding;


    class Bank
    {
        double roi()
        {
            return 0;
        }
    }

        class ICICI extends Bank
        {
            double roi()
            {
                return 10.25;
            }

        }
        class SBI extends Bank
    {

        double roi()
        {
            return 9.10;
        }
    }
    public class Overriding_Demo {
    public static void main(String[] args) {

       SBI s=new SBI();
       s.roi();
        System.out.println(s.roi());

        ICICI ic = new ICICI();
        ic.roi();
        System.out.println(ic.roi());


    }
}
