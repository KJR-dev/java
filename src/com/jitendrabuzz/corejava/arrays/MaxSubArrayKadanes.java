package com.jitendrabuzz.corejava.arrays;

public class MaxSubArrayKadanes {
    public void maxSubArr(int numbers[]) {
        int currSum = 0;
        int maxSum = Integer.MIN_VALUE;
        for (int i = 0; i < numbers.length; i++) {
            currSum = currSum + numbers[i];
            if (currSum < 0) {
                currSum = 0;
            }
            maxSum = Math.max(currSum, maxSum);
        }
        System.out.println("Our max sub array is : " + maxSum);
    }
}
