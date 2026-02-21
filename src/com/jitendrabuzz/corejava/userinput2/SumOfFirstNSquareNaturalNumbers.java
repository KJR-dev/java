package com.jitendrabuzz.corejava.userinput2;

public class SumOfFirstNSquareNaturalNumbers<N extends Number> {
    private N num;

    public void setNum(N num) {
        this.num = num;
    }


    public void sumOfFirstNSquareNumbers() {
        int x = num.intValue();
        int squareNum = 0;
        for (int i = 1; i <= x; i++) {
            squareNum += i * i * i;
        }
        System.out.println("Sum Of First N Natural Numbers is " + squareNum);
    }
}