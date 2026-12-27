package org.example;

import java.util.ArrayList;
import java.util.List;

public class Bank {
    private List<Account> accounts = new ArrayList<>();
    private int nextAccountNum = 1001;

    public void openAccount(String name){
      Account acc = new Account(nextAccountNum,name);
      accounts.add(acc);
      System.out.println("your account has been created Account:"+nextAccountNum );
        nextAccountNum++;
    }

    public Account findAccount(int accountNumber){
        for(Account acc :accounts){
            if(acc.getAccountNumber() == accountNumber){
                return acc;
            }
        }
        return null;
    }
    public void listAccounts(){
        if(accounts.isEmpty()){
            System.out.println("there are no accounts");
            return;
        }
        for(Account acc : accounts){
            System.out.println(acc);
        }
    }
}
