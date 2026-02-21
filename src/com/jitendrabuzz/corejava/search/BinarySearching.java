package com.jitendrabuzz.corejava.search;

public class BinarySearching {
    public int binarySearch(int numbers[], int value) {
        int start = 0, end = numbers.length - 1;

        //[1,2,3,4,5,6,7,8,9]
        //6

        while (start <= end) {
            int mid = (start + end) / 2;

            if (numbers[mid] == value) {
                return mid;
            }

            if (numbers[mid] < value) {
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }
        return -1;
    }
}
