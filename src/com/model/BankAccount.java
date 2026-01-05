package com.model;

public class BankAccount {
    private int accountNumber;
    private long balance;

    public BankAccount(int accountNumber, long balance){
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public synchronized void deposit(long amount){
        System.out.println(Thread.currentThread().getName()+" got the lock and is performing the deposit operation on the Bank Account "+accountNumber);
        balance+=amount;
        System.out.println(Thread.currentThread().getName()+" after performing the deposit operation on the Bank Account "+accountNumber+" the current balance is "+balance);
    }
    public synchronized void withdraw(long amount){
        if(balance-amount < 0){
            System.out.println(Thread.currentThread().getName()+" cannot perform withdraw operation on the Bank Account "+accountNumber+" due to insufficient balance");
        }
        else{
            System.out.println(Thread.currentThread().getName()+" got the lock and is performing the withdraw operation on the Bank Account "+accountNumber);
            balance-=amount;
            System.out.println(Thread.currentThread().getName()+" after performing the withdraw operation on the Bank Account "+accountNumber+" the current balance is "+balance);
            System.out.println(Thread.currentThread().getName()+" did a transaction of Rupees-"+amount);
        }
    }
}
