package com.jitendrabuzz.corejava.arrays;

public class CommonArrays {
    public void CommonArraysDriver() {
//        PrintArray printArray = new PrintArray();
//        printArray.setArr();
//        printArray.getArr();
//
//        GreatestNumber greatestNumber = new GreatestNumber();
//        greatestNumber.setArr();
//        greatestNumber.getArr();
//        System.out.println("Greatest number is " + greatestNumber.checkGreatest());
//
//        SmallestNumber smallestNumber = new SmallestNumber();
//        smallestNumber.setArr();
//        smallestNumber.getArr();
//        System.out.println("Smallest number is " + smallestNumber.checkMinValue());
//
//        Sum sum = new Sum();
//        sum.setArr();
//        sum.getArr();
//        System.out.println("Sum is " + sum.sum());
//
//        Average avg = new Average();
//        avg.setArr();
//        avg.getArr();
//        System.out.println("Sum is " + avg.average());

//        Reverse reverse = new Reverse();
//        int numbers[] = {1, 2, 3, 4, 5};
//        reverse.reverseArr(numbers);
//        for (int i = 0; i < numbers.length; i++) {
//            System.out.print(numbers[i]);
//        }
//
//        Pair pair = new Pair();
//        int numbers2[] = {2, 4, 6, 8, 10};
//        pair.pairArray(numbers2);
//
//        SubArray subArray = new SubArray();
//        subArray.subArr(numbers2);
//
//        MaxSubArrayWithN3 maxSubArrayWithN3 = new MaxSubArrayWithN3();
//        int numbers3[] = {1, -2, 6, -1, 3};
//        System.out.println("Maximum sub array is " + maxSubArrayWithN3.maxSubArr(numbers3));
//
//        MaxSubArrayPrefix maxSubArrayPrefix = new MaxSubArrayPrefix();
//        int numbers4[] = {-2, -3, 4, -1, -2, 1, 5, -3};
//        maxSubArrayPrefix.maxSubArr(numbers4);

//        TrappingRainwater trappingRainwater = new TrappingRainwater();
//        int height[] = {4, 2, 0, 6, 3, 2, 5};
//        System.out.println("Trapped rain water is " + trappingRainwater.trappedRainWater(height));

        BestTimeToBuySellStocks bestTimeToBuySellStocks = new BestTimeToBuySellStocks();
        int price[] = {7, 1, 5, 3, 6, 4};
        System.out.println("Max Profit is " + bestTimeToBuySellStocks.buySellStocks(price));

    }
}
