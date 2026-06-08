package org.example.Day11_MethodandConstructor;

public class Box {
   // Constructor-assign data to variable
    double hight,width,depth;
    Box()
    {
        hight=width=depth=0;

    }
    Box(double h,double w,double d)
    {
        hight=h;
        width=w;
        depth=d;
        System.out.println();

    }
    Box(double len)
    {
        width=hight=depth=len;
    }
    double volumn()
    {
        return(width*hight*depth);
    }
}
