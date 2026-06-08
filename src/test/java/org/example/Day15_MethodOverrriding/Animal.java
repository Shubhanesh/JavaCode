package org.example.Day15_MethodOverrriding;
// Method overriding--same methode name implementation ois different

public class Animal {
    String colour="white";

    void eat(){
        System.out.println("eating method of animal class......");
    }
}
class Dog extends Animal{
    String colour="Black";
    void display(){
        System.out.println(super.colour);
    }
    void eat(){
        System.out.println("eating method of dog class... ");
        //super.eat();

        // super keyword is used when we want to access parent class implemention
        // with creating child class object
    }
}
