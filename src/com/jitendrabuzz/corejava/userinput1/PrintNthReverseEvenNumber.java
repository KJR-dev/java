package com.jitendrabuzz.corejava.userinput1;

import java.util.Scanner;

public class PrintNthReverseEvenNumber {
    public void printNthReverseEvenNumber(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number for print even number in reverse :- ");
        int num = sc.nextInt();
        for (int i = 2 * num; i > 0; i--) {
            if (i % 2 == 0) {
                System.out.println(i);
            }
        }
    }
}
