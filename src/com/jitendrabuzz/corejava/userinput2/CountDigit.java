package com.jitendrabuzz.corejava.userinput2;

public class CountDigit<N extends Number> {
    private N num;

    private void setNum(N num) {
        this.num = num;
    }

    public void countDigit(N num) {
        setNum(num);
        int x = num.intValue();
        int count = 0;
        while (x > 0) {
            int rem = x % 10;
            ++count;
            x /= 10;
        }
        System.out.println("Sum of " + num + " is " + count);
    }
}
