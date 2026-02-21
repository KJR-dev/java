package com.jitendrabuzz.corejava.userinput2;

public class SumOfFirstNNaturalNumbers<N extends Number> {
    private N num;

    public void setNum(N num) {
        this.num = num;
    }

    public N getNum() {
        return num;
    }

    public void sumOfFirstNNaturalNumbers() {
        int x = num.intValue();
        int sum = 0;
        for (int i = 0; i <= x; i++) {
            sum += i;
        }
        System.out.println("Sum Of First N Natural Numbers is " + sum);
    }
}
