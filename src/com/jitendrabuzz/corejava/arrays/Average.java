package com.jitendrabuzz.corejava.arrays;

import java.util.Scanner;

public class Average {
    Scanner sc = new Scanner(System.in);
    private int arr[] = new int[5];

    public void setArr() {
        System.out.println("Enter number for array");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
    }

    public void getArr() {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
        }
    }

    public int average() {
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        return sum / arr.length;
    }
}
