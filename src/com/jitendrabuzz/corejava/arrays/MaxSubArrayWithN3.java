package com.jitendrabuzz.corejava.arrays;

public class MaxSubArrayWithN3 {
    public int maxSubArr(int numbers[]) {           // 1, -2, 6, -1, 3
        int maxNum = Integer.MIN_VALUE;
        for (int i = 0; i < numbers.length; i++) {
            for (int j = i; j < numbers.length; j++) {
                int sum = 0;
                for (int k = i; k <= j; k++) {
                    sum += numbers[k];
                }
                if (sum > maxNum) {
                    maxNum = sum;
                }
            }
        }
        return maxNum;
    }
}
