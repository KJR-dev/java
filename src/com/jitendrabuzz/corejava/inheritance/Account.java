package com.jitendrabuzz.corejava.inheritance;

import com.jitendrabuzz.corejava.inheritance2.Account;

class Customer {
    private Account account;
    private String customerName;

    public Customer(String customerName, int accountNo, double balance) {
        this.customerName = customerName;
        account = new Account();
        account.setAccountNo(accountNo);
        account.setBalance(balance);
    }

    public void deposit(double balance) {
        account.setBalance(account.getBalance() + balance);
    }

    public void withdraw(double balance) {
        if (account.getBalance() > balance && account.getBalance() - balance > 0) {
            account.setBalance(account.getBalance() - balance);
        } else {
            System.out.println("Insufucient balance");
        }
    }

    public void checkBalance() {
        System.out.println("Name " + customerName);
        System.out.println("Account " + account.getAccountNo());
        System.out.println("Balance " + account.getBalance());
    }
}
