package com.jitendrabuzz.javaframework.hashMap;

import java.util.*;

public class SortByValue {
    HashMap<String, Integer> hashMap = new HashMap<>();

    public void add() {
        hashMap.put("A", 2);
        hashMap.put("B", 1);
        hashMap.put("C", 3);
        hashMap.put("D", 5);

        List<Map.Entry<String, Integer>> list = new ArrayList(hashMap.entrySet());

        list.sort(Map.Entry.comparingByValue());

        LinkedHashMap<String, Integer> sortHashMap = new LinkedHashMap<>();

        for (Map.Entry<String, Integer> entry : list) {
            sortHashMap.put(entry.getKey(), entry.getValue());
        }

        System.out.println(sortHashMap);
    }
}
