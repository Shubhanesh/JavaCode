package org.example.Day3_OperatornExpression;

public class Assignment_operator {
    public static void main(String[] args) {
        //  assignment  = += -= *= /=
        int a =10;
        a+=5; //  is similar to a= a+5

        System.out.println(a);

        int b=12;
        System.out.println(b-=2);

        int a1= 2;

        System.out.println(a1*=3);

        int b2=10;
        System.out.println(b2 /=2);

        int d=12;
        d%=2;

        System.out.println(d);


    }
}
