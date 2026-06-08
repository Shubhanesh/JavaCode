package org.example.Day3_OperatornExpression;

public class Operators {
    public static void main(String[] args) {
        // Arithmatic operators + - * %
        int a=10,b=20;
        int result =a+b;
        System.out.println("The sum of a and b is :" + result); // stored result in variable
        System.out.println("The sum of a and b is :"+ (a+b));
        System.out.println("The sub of a and b is :"+ (a-b));
        System.out.println("The mul of a and b is :"+ (a*b));
        System.out.println("The division of a and b is :"+ (a/b));
        System.out.println("The percentage of a and b is :"+ (a%b));



        // Relational/comparison operator > >= < <= == !=
        // returns the boolean value = true or false

        System.out.println(a>b);
        System.out.println(a<b);
        System.out.println(a<=b);
        System.out.println(a==b);
        System.out.println(a != b);
        b=5;
        System.out.println(a<b);
       // System.out.println(b);
        boolean resp= a>b;
        System.out.println(resp);


        // Logical operator && || !
        // returns boolean value true or false

        boolean x=true;
        boolean y=false;

        System.out.println(x&&y);
        System.out.println(x||y);
        System.out.println(!x);
        System.out.println(!y);

        boolean b1 =10>20;
        System.out.println(b1);// false

        boolean b2=20>10;
        System.out.println(b2);// true

        System.out.println(b1 && b2);
        System.out.println(b1 || b2 );

        System.out.println((10<20) && (20>10));
    }

}
