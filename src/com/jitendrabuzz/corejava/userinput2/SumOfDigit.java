package com.jitendrabuzz.corejava.userinput2;

public class SumOfDigit<N extends Number> {
    private N num;

    public void setNum(N num) {
        this.num = num;
    }

    public void sumOfDigit() {
        int x = num.intValue();
        int sum = 0;
        while (x > 0) {
            int rem = x % 10;
            sum += rem;
            x /= 10;
        }
        System.out.println("Sum of " + num + " is " + sum);
    }
}
