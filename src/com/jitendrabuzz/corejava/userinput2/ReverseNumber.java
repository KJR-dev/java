package com.jitendrabuzz.corejava.userinput2;

public class ReverseNumber<N extends Number> {
    private N num;

    public void setNum(N num) {
        this.num = num;
    }

    public N getNum() {
        return num;
    }

    public void reverseNumber() {
        int x = num.intValue();
        int revNum = 0;
        while (x > 0) {
            int rem = x % 10;
            revNum = (revNum * 10) + rem;
            x /= 10;
        }
        System.out.println(revNum + " is reverse number of " + num);
    }
}
