package com.jitendrabuzz.corejava.arrays;

import java.util.Scanner;

public class GreatestNumber {
    Scanner sc = new Scanner(System.in);
    private int arr[] = new int[5];

    public void setArr() {
        System.out.println("Enter value in array");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
    }

    public void getArr() {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
        }
    }

    public int checkGreatest() {
        int maxValue = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if (maxValue < arr[i]) {
                maxValue = arr[i];
            }
        }
        return maxValue;
    }
}
