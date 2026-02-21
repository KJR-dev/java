package com.jitendrabuzz.javaframework.hashMap;

import java.util.HashMap;

public class NonRepeated {
    String name = "Jitendra Sahoo";
    HashMap<Character, Integer> hashMap = new HashMap<>();

    public void nonRepeated() {
        for (char ch : name.toCharArray()) {
            hashMap.put(ch, hashMap.getOrDefault(ch, 0) + 1);
        }
        for (char ch : name.toCharArray()) {
            if (hashMap.get(ch) == 1) {
                System.out.println("First non-repeated character: " + ch);
                break;
            }
        }
    }
}
