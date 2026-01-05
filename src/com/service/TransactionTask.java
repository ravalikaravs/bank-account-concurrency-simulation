package com.service;

import com.model.BankAccount;
import com.model.TransactionType;

public class TransactionTask implements Runnable {
    private BankAccount bankAccount;
    private long amount;
    private TransactionType transactionType;
    public TransactionTask(BankAccount bankAccount, long amount, TransactionType transactionType){
        this.bankAccount = bankAccount;
        this.amount = amount;
        this.transactionType = transactionType;
    }
    public void run(){
        if(transactionType == TransactionType.DEPOSIT){
            bankAccount.deposit(amount);
        }
        else{
            bankAccount.withdraw(amount);
        }
    }
}
