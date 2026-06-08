package org.example.Day20_Collections;

import java.util.ArrayList;
import java.util.Iterator;

public class Arraylist_Demo {
    public static void main(String[] args) {
        //Declaration
        ArrayList mylist=new ArrayList();
       // List mylist1=  new ArrayList();

        //ArrayList<Integer>ml =new ArrayList<Integer>(); //wrapper class homogeneous data

        // adding data
        mylist.add(100);
        mylist.add("Welcome");
        mylist.add('A');
        mylist.add(true);
        mylist.add(null);
        mylist.add(null);
        mylist.add(100);

       // System.out.println("size of arraylist:" +mylist.size());

        System.out.println(mylist);
        //Remove elements from arraylist

        mylist.remove(6);
        //System.out.println(mylist);

        //insert element in array
        mylist.add(3,"shubha");
        //System.out.println(mylist);

        //Modification
        mylist.set(1,"go");
        //System.out.println(mylist);

        //Access specific element
      Object b= mylist.get(3);
       // System.out.println(b);
       // System.out.println(mylist.get(3));

        //Reading all element from arraylist
        //using normal forloop

        for(int i=0; i<mylist.size();i++){
            //System.out.println(mylist.get(i));

        }
        // Using for each loop
        for(Object x:mylist){
            //System.out.println(x);
        }

        //Using iterator

        Iterator it=mylist.iterator();
        while (it.hasNext()) //it will check every next iteration element present or not
        {
            System.out.println(it.next());//the element which is focus by hasnext will print by next
        }

        //checking arraylist is empty or not
        //System.out.println("Is arraylist empty? :" + mylist.isEmpty());


        //Remove more than one element at time

        ArrayList mylist2=new ArrayList();
        mylist2.add("go");
        mylist2.add(null);

        mylist.removeAll(mylist2);
        System.out.println(mylist);

        //Remove/clear all elements
        mylist.clear();
        System.out.println("Is arraylist empty? :" + mylist.isEmpty());






    }
}
