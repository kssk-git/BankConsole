package org.example;


import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
      Bank bank = new Bank();
        Scanner sc = new Scanner(System.in);

        while (true){
            System.out.println("-----------------------------------------------------");
            System.out.println("\n1. Open Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. List Accounts");
            System.out.println("5. Exit");
            System.out.println("Choice:");
            int choice = sc.nextInt();
            sc.nextLine();

            if(choice == 1){
                System.out.println("Name:");
                String name = sc.nextLine();
                bank.openAccount(name);
            }
            else if (choice == 2) {
                System.out.println("Account Number:");
                int accountNumber = sc.nextInt();
                System.out.println("Amount:");
                double amount = sc.nextInt();
                Account acc = bank.findAccount(accountNumber);
                if(acc == null){
                    System.out.println("Cannot Find Account");
                }
                else acc.deposit(amount);
            }
            else if (choice == 3) {
                System.out.println("Account Number:");
                int accountNumber = sc.nextInt();
                System.out.println("Amount:");
                double amount = sc.nextInt();
                Account acc = bank.findAccount(accountNumber);
                if (acc == null ){
                    System.out.println("Cannot Find Account");
                }
                else acc.withdraw(amount);
            }
            else if (choice == 4){
                bank.listAccounts();
            }
           else if(choice == 5){
                System.out.println(" Thanks For Using Bank Console");
                break;
            }
           else
                System.out.println("wrong choice");
        }
    }
}