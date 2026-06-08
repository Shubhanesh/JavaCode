package org.example.Day11_MethodandConstructor;

public class CreatingMain {
    public static void main(String[] args) {
        Method_Demo md=new Method_Demo();
        md.m1();
        String s=md.m2();
        System.out.println(md.m2());
        System.out.println(s);

        md.m3("Shubhanesh");

       String s1= md.m4("Pune");
        System.out.println(s1);

    }
}
