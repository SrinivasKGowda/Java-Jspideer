package com.jspider.encapsulation;

 class Account {

    private  double balance;
    private  long accNo;

    //write
    public  void  setBalance(double balance)
    {
        if(balance >=0) {
            this.balance = balance;
        }
    }
    //read
    public  double getBalance()
    {
        return  this.balance;
    }
     //read
    public  long getAccNo()
    {
        return  this.accNo;
    }
}
//Business  Logics
class  AccountService
{
    Account a1 = new Account();

    public void withdraw(double amount) {
        double tempBalance = a1.getBalance() - amount;
        if (tempBalance >= 0) {
            a1.setBalance(tempBalance);
        } else {
            System.out.println("Insufficient balance!");
        }
    }

    public void deposite(double amount) {
        double tempBalance = a1.getBalance() + amount;
        a1.setBalance(tempBalance);
    }


    public  void  showbalance()
    {
        System.out.println("Balance : "+a1.getBalance());
    }

}
public  class  MainClass {
    public static void main(String[] args) {

        System.out.println("program stars..");
        AccountService as1 = new AccountService();
        as1.showbalance();
        as1.deposite( 5000);
        as1.showbalance();
        as1.withdraw(2000);
        as1.showbalance();
    }
}