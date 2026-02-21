package com.jitendrabuzz.javaframework.hashMap;

import java.util.HashMap;

public class Duplicate {
    int arr[] = {1, 2, 3, 4, 5, 5, 6, 3, 4, 2, 7};
    HashMap<Integer, Boolean> hash = new HashMap<>();

    public void removeDuplicate() {
        for (int num : arr) {
            if (!hash.containsKey(num)) {
                hash.put(num, true);
            }
        }
        System.out.println("After remove duplicate " + hash);
    }
}
