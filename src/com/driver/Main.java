package com.driver;

import com.model.BankAccount;
import com.model.TransactionType;
import com.service.TransactionTask;

public class Main {
    public static void main(String[] args) {
        BankAccount bankAccount1 = new BankAccount(1,30000);
        TransactionTask transactionTask = new TransactionTask(bankAccount1,2000,TransactionType.DEPOSIT);
        Thread t1 = new Thread(transactionTask);
        TransactionTask transactionTask2 = new TransactionTask(bankAccount1,2000,TransactionType.WITHDRAW);
        Thread t2 = new Thread(transactionTask2);
        TransactionTask transactionTask3 = new TransactionTask(bankAccount1,2000,TransactionType.DEPOSIT);
        Thread t3 = new Thread(transactionTask3);
        t1.start();
        t2.start();
        t3.start();
    }
}
