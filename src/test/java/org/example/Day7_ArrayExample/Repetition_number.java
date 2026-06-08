package org.example.Day7_ArrayExample;

public class Repetition_number {
    public static void main(String[] args) {
        int a[]= {100,200,100,300,100};
        int num=100;
        int count=0;
        for(int x:a){
            if (x==num){
                count++;
            }
            System.out.println(x);
        }
        System.out.println(count);
    }
}
