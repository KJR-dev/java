package com.jitendrabuzz.corejava.packageandimport;

public class Quadratic {
    private int num1, num2, num3;

    public void setValue(int num1, int num2, int num3) {
        this.num1 = num1;
        this.num2 = num2;
        this.num3 = num3;
    }

    public void showValue() {
        System.out.println("num1 is :- " + num1);
        System.out.println("num2 is :- " + num2);
        System.out.println("num3 is :- " + num3);
    }

    public void calculateQuadratic() {
        double x, y;
        x = (-num2 + Math.sqrt(num2 * num2 - 4 * num1 * num3)) / (2 * num1);
        y = (-num2 - Math.sqrt(num2 * num2 - 4 * num1 * num3)) / (2 * num1);
        System.out.println("Root 1 = " + x);
        System.out.println("Root 2 = " + y);
    }
}
