package com.ganesh.app;

public class App {
    public static void main(String[] args) {
        BankAccount account = new BankAccount("ACC-1001", "Ganesh", 5000.00);
        System.out.println("Account Holder: " + account.getHolderName() + " (" + account.getAccountNumber() + ")");
        System.out.println("Initial Balance: " + account.getBalance());

        account.deposit(2500.00);
        System.out.println("After Deposit of 2500.0: " + account.getBalance());

        account.withdraw(1200.00);
        System.out.println("After Withdrawal of 1200.0: " + account.getBalance());
    }
}
