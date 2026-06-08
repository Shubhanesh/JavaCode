package org.example.Day13_ThisnStaticKey;

public class ThisKey_Demo {
    int x;  // instance /class variable
    int y;

    ThisKey_Demo(int x,int y) // Constructor ,locable variable
    {
        /* When local variable and class variable have different name
            output will display 100 and 200 but when name is same it will give zero
            output so we used this key word with same name of local n class variable

         */
        //x=a;
       // y=b;
        this.x=x;   //using this key word we give same name of both variable
        this.y=y;

    }
    void displayData()
    {
        System.out.println(x);
        System.out.println(y);
    }

    public static void main(String[] args) {
        ThisKey_Demo th=new ThisKey_Demo(100,200);
        th.displayData();
    }
}
