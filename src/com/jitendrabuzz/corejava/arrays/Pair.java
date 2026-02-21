package com.jitendrabuzz.corejava.arrays;

public class Pair {
    public void pairArray(int numbers[]) {
        for (int i = 0; i < numbers.length; i++) {
            for (int j = i + 1; j < numbers.length; j++) {
                System.out.print(" (" + numbers[i] + numbers[j] + ") ");
            }
            System.out.println();
        }
    }
}
