package com.jitendrabuzz.corejava.userinput1;

import java.util.Scanner;

public class PrintNthSquaresNaturalNumber {
    Scanner sc;

    public void printNthSquaresNaturalNumber(String[] args) {
        sc = new Scanner(System.in);
        System.out.println("Enter a number :- ");
        int num = sc.nextInt();
        for (int i = 0; i <= num; i++) {
            System.out.println(i * i);
        }
    }
}
