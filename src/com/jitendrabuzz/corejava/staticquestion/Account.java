//Define a class Account to represent a bank account. Create accountNumber, customerName, balance as instance members and rateOfinterest as static variable.
//Provide member functions for the following operations
//A. Set account number
//B. Set customer name
//C. Set balance
//D. Set rate of interest
//E. Calculate simple interest (take time as an argument)
//F. Get account number
//G. Get balance
//H. Get customer name

package com.jitendrabuzz.corejava.staticquestion;

public class Account {
    private int accountNumber;
    private String customerName;
    private int balance;
    static double rateOfInterest;

    public void setAccountNumber(int accountNumber) {
        this.accountNumber = accountNumber;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public void setBalance(int balance) {
        this.balance = balance;
    }

    public static void setRateOfInterest(double rate) {
        rateOfInterest = rate;
    }

    public double calculateSimpleInterest(int time) {
        return (balance * rateOfInterest * time) / 100;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public int getBalance() {
        return balance;
    }

    public String getCustomerName() {
        return customerName;
    }
}
