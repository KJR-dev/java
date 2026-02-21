package com.jitendrabuzz.corejava.userinput2;

import java.util.Scanner;

public class UserInput2Common {
    public void userInput2Driver() {
        Scanner sc = new Scanner(System.in);
        int num1, num2, num3;
//        CheckEvenOdd<Integer> checkEvenOdd = new CheckEvenOdd<>();
//        System.out.println("Enter a number to check odd even ");
//        num1 = sc.nextInt();
//        checkEvenOdd.setNum(num1);
//        System.out.println("Num is " + checkEvenOdd.getNum());
//        checkEvenOdd.checkEvenOdd();
//
//        GreatestThreeNumbers<Integer, Integer, Integer> greatestThreeNumbers = new GreatestThreeNumbers<>();
//        System.out.println("Enter a first number to check greatest");
//        num1 = sc.nextInt();
//        System.out.println("Enter a second number to check greatest");
//        num2 = sc.nextInt();
//        System.out.println("Enter a third number to check greatest");
//        num3 = sc.nextInt();
//        greatestThreeNumbers.setNumber(num1, num2, num3);
//        greatestThreeNumbers.checkGreatestNumber();
//
//        CountDigit<Integer> countDigit = new CountDigit<>();
//        System.out.println("Enter a number to count digits");
//        num1 = sc.nextInt();
//        countDigit.countDigit(num1);

        ReverseNumber<Integer> reverseNumber = new ReverseNumber<>();
        System.out.println("Enter a number for view reverse number");
        num1 = sc.nextInt();
        reverseNumber.setNum(num1);
        System.out.println("Enter number is " + num1);
        reverseNumber.reverseNumber();

        SumOfFirstNNaturalNumbers<Integer> sumOfFirstNNaturalNumbers = new SumOfFirstNNaturalNumbers<>();
        System.out.println("Enter a number for Sum Of First N Natural Numbers");
        num1 = sc.nextInt();
        sumOfFirstNNaturalNumbers.setNum(num1);
        sumOfFirstNNaturalNumbers.sumOfFirstNNaturalNumbers();

        SumOfFirstNOddNaturalNumbers<Integer> sumOfFirstNOddNaturalNumbers = new SumOfFirstNOddNaturalNumbers<>();
        System.out.println("Enter a number for Sum Of First N Odd Numbers");
        num1 = sc.nextInt();
        sumOfFirstNOddNaturalNumbers.setNum(num1);
        sumOfFirstNOddNaturalNumbers.sumOfOddNumbers();

        SumOfFirstNEvenNaturalNumbers<Integer> sumOfFirstNEvenNaturalNumbers = new SumOfFirstNEvenNaturalNumbers<>();
        System.out.println("Enter a number for Sum Of First N Odd Numbers");
        num1 = sc.nextInt();
        sumOfFirstNEvenNaturalNumbers.setNum(num1);
        sumOfFirstNEvenNaturalNumbers.sumOfEvenNumbers();

        SumOfFirstNSquareNaturalNumbers<Integer> sumOfFirstNSquareNaturalNumbers = new SumOfFirstNSquareNaturalNumbers<>();
        System.out.println("Enter a number for Sum Of N Square Numbers");
        num1 = sc.nextInt();
        sumOfFirstNSquareNaturalNumbers.setNum(num1);
        sumOfFirstNSquareNaturalNumbers.sumOfFirstNSquareNumbers();

        SumOfDigit<Integer> sumOfDigit = new SumOfDigit<>();
        System.out.println("Enter a number for Sum Of digit ");
        num1 = sc.nextInt();
        sumOfDigit.setNum(num1);
        sumOfDigit.sumOfDigit();

        FactorialNum<Integer> factorialNum = new FactorialNum<>();
        System.out.println("Enter a number for factorial of number ");
        num1 = sc.nextInt();
        factorialNum.setNum(num1);
        factorialNum.factorialNum();
    }
}
