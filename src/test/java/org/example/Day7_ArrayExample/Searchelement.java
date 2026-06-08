package org.example.Day7_ArrayExample;

public class Searchelement {
    public static void main(String[] args) {
        int a[]= {10,20,46,30,40};
        int search_ele=30;
        boolean status=false;

        for(int i=0;i<a.length;i++)
        {
            if(a[i]==search_ele){
                System.out.println("Element found " + 30);
                status=true;
                break;
            }
        }
        if(status==false) {
            System.out.println("element not found");
        }
    }
}
