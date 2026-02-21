package com.jitendrabuzz.corejava.userinput1;

import java.util.Scanner;

public class PrintNthReverseOddNumber {
    public void printNthReverseOddNumber(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number for print odd number in reverse :- ");
        int num = sc.nextInt();
        for (int i = 2 * num; i > 0; i--) {
            if (i % 2 != 0) {
                System.out.println(i);
            }
        }
    }
}
