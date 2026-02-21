package com.jitendrabuzz.corejava.arrays;

public class TrappingRainwater {
    protected int calculateRainWater(int height[]) {
        int trappedRainWater = 0;
        int length = height.length;

        // Calculate left max height
        int leftArray[] = new int[length];

        leftArray[0] = height[0];
        for (int i = 1; i < length; i++) {
            leftArray[i] = Math.max(height[i], leftArray[i - 1]);
        }

        // Calculate right max height
        int rightArray[] = new int[length];

        rightArray[length - 1] = height[length - 1];
        for (int i = length - 2; i >= 0; i--) {
            rightArray[i] = Math.max(height[i], rightArray[i + 1]);
        }

        // Calculate trapped water
        // loop
        for (int i = 0; i < length; i++) {
            int waterLevel = Math.min(leftArray[i], rightArray[i]);
            trappedRainWater += waterLevel - height[i];
        }

        return trappedRainWater;
    }

    public int trappedRainWater(int height[]) {
        return calculateRainWater(height);
    }
}
