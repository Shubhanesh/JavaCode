package org.example.Day11_MethodandConstructor;

public class AccountMain {
    public static void main(String[] args) {


        Account ac = new Account();
        ac.setAccountno(11111);
        System.out.println(ac.getAccountno());

        ac.setName("Aman");
        System.out.println(ac.getName());

        ac.setAmount(12345.6789);
        System.out.println(ac.getAmount());
    }
}
