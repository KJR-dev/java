package com.jitendrabuzz.corejava.userinput1;

import java.util.Scanner;

public class PrintReverseNaturalNumber {
    public void printReverseNaturalNumber(String[] args) {
        System.out.println("Enter a number :- ");
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        for (int i = num; i > 0; i--) {
            System.out.println(i);
        }
    }
}
