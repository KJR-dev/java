package com.jitendrabuzz.corejava.arrays;

import java.util.Scanner;

public class PrintArray {
    Scanner sc = new Scanner(System.in);
    private int arr[] = new int[5];

    public void setArr() {
        System.out.println("Insert value in arrays");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
    }

    public void getArr() {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
        }
    }

}
