package org.example.Day5_LoopsnJump;

public class For_loop {
    public static void main(String[] args) {
        /*for(int i=1 ;i<=10;i++){
            System.out.println(i);
        }

         */
        for(int i=1;i<=10;i++){
            if (i%2==0){
                System.out.println(i+ "even");
            }
            else{
                System.out.println(i+ "odd");
            }
        }
    }
}
