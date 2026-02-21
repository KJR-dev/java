package com.jitendrabuzz.corejava.userinput2;

public class FactorialNum<N extends Number> {
    private N num;

    public void setNum(N num) {
        this.num = num;
    }

    public void factorialNum() {
        int x = num.intValue();
        int fact = 1;
        while (x > 1) {
            fact *= x;
            x--;
        }
        System.out.println(num + " Of factorial is " + fact);
    }
}
