package org.example.Day20_Collections;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

public class HashMapDemo {
    public static void main(String[] args) {
        //Declaration

       // HashMap hm=new HashMap();
      //  Map hmm =new HashMap();
        HashMap<Integer,String> hm1=new HashMap<Integer,String>();
        //adding data
        hm1.put(101,"shubha");
        hm1.put(101,"Pune");
        hm1.put(102,"Engg");
        hm1.put(103,"VOIS");
        hm1.put(104,"Ganu");
        hm1.put(105,"Aher");
        hm1.put(106,"shubha");
        //System.out.println(hm1);

        //size
       // System.out.println(hm1.size());

        //Remove
        //System.out.println(hm1.remove(103));
        //System.out.println(hm1);
        //access the value of key
        //System.out.println(hm1.get(101));

        //get all the key
        //System.out.println(hm1.keySet());

        //get all the value
        //System.out.println(hm1.values());

        //get key-value
        //System.out.println(hm1.entrySet());


        //Reading data from
        //enhance forloop
        for(int k:hm1.keySet()){
            System.out.println(k+""+hm1.get(k));

        }
        //using iterator
        Iterator<Map.Entry<Integer,String>>it= hm1.entrySet().iterator();
        while (it.hasNext()){
          Map.Entry<Integer,String> entry=it.next();
            System.out.println(entry.getKey()+""+entry.getValue());
        }
        //clear
        hm1.clear();
        System.out.println(hm1.isEmpty());

    }
}
