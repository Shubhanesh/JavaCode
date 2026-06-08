package org.example.Day3_OperatornExpression;

public class IncrementOperator {
    // ++ increment operator
    public static void main(String[] args) {
        int a=10, b=30;

        System.out.println(a); //10
        a++;  // a+1
        System.out.println(a);//11

        // post increment
        int res = a++;
        System.out.println(res); //11

        // pre increment

        int res1 = ++a;  // here value of a is 12
        System.out.println(res1);//13


    }
}
