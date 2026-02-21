package com.jitendrabuzz.corejava.search;

public class LinearSearching {
    private int arr[] = {12, 34, 56, 23, 34};

    public boolean search(int num) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == num) {
                return true;
            }
        }
        return false;
    }
}
