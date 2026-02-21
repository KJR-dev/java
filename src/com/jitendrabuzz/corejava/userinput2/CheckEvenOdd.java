package com.jitendrabuzz.corejava.userinput2;

import java.util.Scanner;

public class CheckEvenOdd<N extends Number> {
    private N num;
    Scanner sc = new Scanner(System.in);

    public void setNum(N num) {
        this.num = num;
    }

    public N getNum() {
        return num;
    }

    public void checkEvenOdd() {
        int value = num.intValue();
        if (value % 2 == 0) {
            System.out.println(num + " is even number");
        } else {
            System.out.println(num + " is odd number");
        }
    }
}