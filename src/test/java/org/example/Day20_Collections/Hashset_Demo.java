package org.example.Day20_Collections;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class Hashset_Demo {
    public static void main(String[] args) {


        HashSet myset = new HashSet<>();

        //Set myset1=new HashSet();
        // HashSet<String> myset2=new HashSet<String>();
        // HashSet<Integer> myset22=new HashSet<Integer>();

        myset.add(100);
        myset.add(100);
        myset.add("Welcome");
        myset.add(10.10);
        myset.add('A');
        myset.add(true);
        myset.add(null);
        myset.add(null);
        System.out.println(myset);//removed duplicate and null in output

        //size
        System.out.println(myset.size());

        //Remove specific element

        myset.remove(10.1);
        //System.out.println("Afeter Removing;"+myset);

        //Insertion --is not possible because values not stored in proper order
        //access specific element-not possible but there is below alternative

        //Convert hashset into arraylist

        ArrayList al=new ArrayList(myset);
        //System.out.println(al);
        //System.out.println(al.get(2));

        //Read the all data
       // normal for loop not possible-because don't have index'
        for(Object x:myset){
            System.out.println(x);
        }

        //using iterator
        Iterator it= myset.iterator();

        while(it.hasNext()){
            System.out.println(it.next());

        }
        // can't remove multiple element

        //Clearning all element
        myset.clear();
        System.out.println(myset.isEmpty());
    }
}