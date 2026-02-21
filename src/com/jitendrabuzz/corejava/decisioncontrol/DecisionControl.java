package com.jitendrabuzz.corejava.decisioncontrol;

public class DecisionControl {
    public void divisible() {
        int x = 25;
        if (x % 5 == 0) {
            System.out.println(x + " is divisibile by 5");
        } else {
            System.out.println(x + " is not divisibile by 5");
        }
    }// Write a program to check whether a given number is divisible by 5 or not

    public void evenOdd() {
        int x = 25;
        if (x % 2 == 0) {
            System.out.println(x + " is even number"); // Write a program to check whether a given number is even or odd
        } else {
            System.out.println(x + " is odd number");
        }
    }

    public void evenOddWithoutModulo() {
        int x = 24;
        if ((x & 1) == 1) {
            System.out.println(x + " is odd number"); // Write a program to check whether a given number is even or odd without modulo operator
        } else {
            System.out.println(x + " is even number");
        }
    }

    public void positiveNonpositive() {
        int x = 4;
        if (x > 0) {
            System.out.println(x + " is positive number"); // Write a program to check whether a given number is positive or non positive
        } else {
            System.out.println(x + "is non positive number");
        }
    }

    public void isGreaterNumber() {  // Write a program to print greater between two numbers.
        int x = 5;
        int y = 6;

        if (x > y) {
            System.out.println(x + " is greatest number");
        } else {
            System.out.println(y + " is greatest number");
        }
    }

    public void isZeroPositiveNegative() {   // Write a program to check whether a given number is positive, negative or zero.
        int x = 4;
        if (x == 0) {
            System.out.println(x + " is zero");
        } else if (x > 0) {
            System.out.println(x + " is positive number");
        } else {
            System.out.println(x + " is negative number");
        }
    }

    public void isGreatestBetweenThree() { // Write a program to print greater among three numbers
        int x = 5;
        int y = 6;
        int z = 9;
        if (x > y && x > z) {
            System.out.println(x + " is greatest number");
        } else if (y > z) {
            System.out.println(y + " is greatest number");
        } else {
            System.out.println(z + " is greatest number");
        }
    }

    public void isCheckAlphaOrDigit() {
        char ch = 'a';
        if (ch >= 'a' && ch <= 'z' || ch >= 'A' && ch <= 'Z') {
            System.out.println(ch + " is character");
        } else if (ch >= '0' && ch <= '9') {
            System.out.println(ch + " is a Digit");
        } else {
            System.out.println(ch + " is a Special Character");
        }
    }

    public void isThreeDigitOrNot() {
        int x = 1234;
        int temp = x;
        int count = 0;
        while (x > 0) {
            int rem = x % 10;
            ++count;
            x /= 10;
        }
        if (count == 3) {
            System.out.println(temp + " is three digit number");
        } else {
            System.out.println(temp + " is not three digit number");
        }
    }

    public void isDivisibleBy5Or7() {
        int x = 49;
        if (x % 5 == 0) {
            System.out.println(x + " is divisible by 5");
        }
        if (x % 7 == 0) {
            System.out.println(x + " is divisible by 7");
        }
    }
}
