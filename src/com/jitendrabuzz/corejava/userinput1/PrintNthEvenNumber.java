package com.jitendrabuzz.corejava.userinput1;

import java.util.Scanner;

public class PrintNthEvenNumber {
    public void printNthEvenNumber(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number for print even number");
        int num = sc.nextInt();
        for (int i = 0; i <= 2 * num; i++) {
            if (i % 2 == 0) {
                System.out.println(i);
            }
        }
    }
}
