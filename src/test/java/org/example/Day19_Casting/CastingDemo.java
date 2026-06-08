package org.example.Day19_Casting;

public class CastingDemo {
    public static void main(String[] args) {
        // Upcasting => int-> long;float->double

        int a=10;
        long l=a;
        System.out.println(l);

        float f=10.23f;
        double d=f;
        System.out.println(d);

        //downcasting=> long-> int;Larger=>smaller

        long lg=1456;
        int i=(int)lg;
        System.out.println(i);

        double dvalue= 189.234;
        float fv=(float)dvalue;
        System.out.println(fv);


        int c=10;
        double db=c;
        System.out.println(db);//upcasting smaller to larger


        double di=10.5;
        int i1=(int)di;
        System.out.println(i1);// downcasting

    }
}
