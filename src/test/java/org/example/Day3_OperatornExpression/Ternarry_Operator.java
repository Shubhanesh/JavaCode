package org.example.Day3_OperatornExpression;

//import jdk.jfr.snippets.Snippets;

//import java.sql.SQLOutput;

public class Ternarry_Operator {
    public static void main(String[] args) {


        // syntax var=exp? result1:result2
        int a = 200, b = 100;

        int x = (a > b) ? a : b;
        System.out.println(x);

        int y = (a < b) ? a : b;
        System.out.println(y);

        //Ex01
        int s=(1==1)?200:100;
        System.out.println(s);

        //Ex02

        int m= (1==2)?10:20;
        System.out.println(m);

        //Ex03
  int personage=30;
      String m1 =(personage>18)?"Eligible":"Not eligible";
        System.out.println(m1);

    }
}