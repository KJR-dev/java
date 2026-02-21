package com.jitendrabuzz.corejava.wrapperclasse;

public class CommandLineArguments {
    public void addTwoNumbers(String[] args) {
        if (args.length < 2) {
            System.out.println("Please provide two number");
            return;
        }
        int num1 = Integer.parseInt(args[0]);
        int num2 = Integer.parseInt(args[1]);
        int sum = num1 + num2;
        System.out.println("Sum is " + sum);
    }

    public void addNthNumbers(String[] args) {
        int sum = 0;
        for (int i = 0; i < 5; i++) {
            sum += Integer.parseInt(args[i]);
        }
        System.out.println("Sum is " + sum);
    }

    public void printString(String[] args) {
        for (int i = 5; i < 10; i++) {
            System.out.println(args[i]);
        }
    }

    public void lcm(String[] args) {
        int num1 = Integer.parseInt(args[0]);
        int num2 = Integer.parseInt(args[1]);
        int L;
        for (L = num1 > num2 ? num1 : num2; L <= num1 * num2; L++) {
            if (L % num1 == 0 && L % num2 == 0)
                break;
        }
        System.out.println("LCM is " + L);
    }

    public void isPrime(String[] args) {
        for (int i = 0; i < 5; i++) {
            int j;
            if (Integer.parseInt(args[i]) == 1 && Integer.parseInt(args[i]) == 2)
                System.out.println(args[i] + " is prime number");
            for (j = 2; j < Integer.parseInt(args[i]); j++) {
                if (Integer.parseInt(args[i]) % j == 0)
                    break;
            }
            if (j == Integer.parseInt(args[i]))
                System.out.println(args[i] + " is prime number");
            else
                System.out.println(args[i] + " is not prime number");
        }
    }

    public void factorial(String[] args) {
        int x = Integer.parseInt(args[0]);
        int fact = 1;
        for (int i = x; i > 1; i--) {
            fact *= i;
        }
        System.out.println(args[0] + " of factorial is " + fact);
    }

    public void sumOfDigit(String[] args) {
        int num = Integer.parseInt(args[10]);
        int sum = 0;
        while (num > 0) {
            int rem = num % 10;
            sum += rem;
            num /= 10;
        }
        System.out.println(args[10] + " sum of " + args[10] + " digit is " + sum);
    }

    public void greatestNum(String[] args) {
        int max = Integer.parseInt(args[0]);
        for (int i = 0; i < 5; i++) {
            if (max < Integer.parseInt(args[i]))
                max = Integer.parseInt(args[i]);
        }
        System.out.println("greatest number is " + max);
    }

    public void hcf(String[] args) {
        int num1 = Integer.parseInt(args[0]);
        int num2 = Integer.parseInt(args[1]);
        int H = num1;
        for (H = num1 < num2 ? num1 : num2; H >= 1; H--) {
            if (num1 % H == 0 && num2 % H == 0)
                break;
        }
        System.out.println("HCF is " + H);
    }
}

