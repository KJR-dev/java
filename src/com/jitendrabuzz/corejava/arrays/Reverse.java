package com.jitendrabuzz.corejava.arrays;

public class Reverse {
    public void reverseArr(int numbers[]) {
        int first = 0, last = numbers.length - 1;
        while (first < last) {
            int temp = numbers[last];
            numbers[last] = numbers[first];
            numbers[first] = temp;
            first++;
            last--;
        }
    }
}
