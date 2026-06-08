package org.example.Day10_ObjectnClass;

public class ObjConceptMain {
    public static void main(String[] args) {
        ObjectConcept obj= new ObjectConcept();
        obj.id=123;
        obj.add="Pune";
        obj.name="shubha";
        obj.sal=90000;
        obj.display();

        ObjectConcept obj1= new ObjectConcept();
        obj1.id=1234;
        obj1.add="delhi";
        obj1.name="Ganu";
        obj1.sal=80000;
        obj1.display();
    }
}
