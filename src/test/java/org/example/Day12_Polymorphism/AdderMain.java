package org.example.Day12_Polymorphism;

public class AdderMain {
    public static void main(String[] args) {
        Adder ad=new Adder();
        ad.sum();
        ad.sum(10,5);
        ad.sum(10.5 ,90);
        ad.sum(34,20.20);
        ad.sum(10,5,5);
    }
}
