package org.example;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Account {
    private int accountNumber;
    private String holderName;
    private double balance;
    private List<Transaction> transactions = new ArrayList<>();
    public Account(int accountNumber, String holderName) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance=0;
    }

    public String getHolderName() {
        return holderName;
    }

    public double getBalance() {
        return balance;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public List<Transaction> getTransactions() {
        return Collections.unmodifiableList(transactions);
    }

    public void withdraw(double amount){
        if(amount<=0){
            System.out.println("amount should be positive");
            return;
        }

        if(amount>balance) {
            System.out.println("insufficient balance");
            return;
        }
            balance = balance-amount;
        transactions.add(new Transaction(Transaction.Type.WITHDRAWAL , amount));
        System.out.println("Withdrawal successful. Remaining balance: " +
                String.format("%.2f", balance));
    }


    public void deposit(double amount){
        if (amount<=0){
            System.out.println("amount should be positive");
            return;
        }
        balance = balance+amount;
        transactions.add(new Transaction(Transaction.Type.DEPOSIT,amount));
        System.out.println("Deposit successful. Updated balance: " +
                String.format("%.2f", balance));

    }

    public String toString(){
        return " Account Number : " + accountNumber +
                "| Holder Name : " + holderName +
                "|  Balance : " + String.format("%.2f", balance) ;
    }
}
