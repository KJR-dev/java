package com.jitendrabuzz.corejava.userinput1;

import java.util.Scanner;

public class PrintNaturalNumber {
    Scanner sc;

    public void printNumber(String[] args) {
        sc = new Scanner(System.in);
        System.out.println("Enter a number :- ");
        int num = sc.nextInt();
        for (int i = 0; i <= num; i++) {
            System.out.println(i);
        }
    }
}
