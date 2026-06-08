package org.example.Day11_MethodandConstructor;

public class Account {
    public int getAccountno() {
        return accountno;
    }

    public void setAccountno(int accountno) {
        this.accountno = accountno;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

   private int accountno; // class level variable
   private String name;
  private double amount;

    /*void setaccountno(int acc)  // acc is local variable
    {
    // local variable and class level variable cant be same name
    because system will confused ewhich variable call
    // by using this keyword we can used same variable name
    this keyword always refer class
       accountno=acc;

    }
   int getaccountno()
    {
        return accountno;
    }

     */

}