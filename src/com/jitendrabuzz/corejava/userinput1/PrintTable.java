package com.jitendrabuzz.corejava.userinput1;

import java.util.Scanner;

public class PrintTable {
    Scanner sc;

    public void printTable(String[] args) {
        sc = new Scanner(System.in);
        System.out.println("Enter a number for print table :- ");
        int num = sc.nextInt();
        for (int i = 1; i <= 10; i++) {
            System.out.println(num + " * " + i + " " + " = " + num * i);
        }
    }
}
