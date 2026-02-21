package com.jitendrabuzz.corejava.search;

public class CommonSearching {
    public void commonSearchingDriver() {
        LinearSearching linearSearching = new LinearSearching();
        if (linearSearching.search(34) == true) {
            System.out.println("Number available in arrays");
        } else {
            System.out.println("Number not available in arrays");
        }

        BinarySearching binarySearching = new BinarySearching();
        int numbers[] = {1, 2, 3, 4, 5, 6, 7, 8, 9};
        int key = 7;
        System.out.println("index is " + binarySearching.binarySearch(numbers, key));

    }
}
