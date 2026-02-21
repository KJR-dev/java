package com.jitendrabuzz.corejava.userinput1;

import java.util.Scanner;

public class PrintNthOddNumber {
    public void printNthOddNumber(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number for print odd number");
        int num = sc.nextInt();
        for (int i = 0; i <= 2 * num; i++) {
            if (i % 2 != 0) {
                System.out.println(i);
            }
        }
    }
}
