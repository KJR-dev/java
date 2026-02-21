package com.jitendrabuzz.corejava.userinput2;

public class SumOfFirstNEvenNaturalNumbers<N extends Number> {
    private N num;

    public void setNum(N num) {
        this.num = num;
    }

    public void sumOfEvenNumbers() {
        int x = num.intValue();
        int sum = 0;
        for (int i = 0; i <= x; i++) {
            if (i % 2 == 0) {
                sum += i;
            }
        }
        System.out.println("Sum Of First N Even Natural Numbers is " + sum);
    }
}
