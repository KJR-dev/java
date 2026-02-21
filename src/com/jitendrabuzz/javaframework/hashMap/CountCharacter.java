package com.jitendrabuzz.javaframework.hashMap;

import java.util.HashMap;

public class CountCharacter {
    private String word;
    HashMap<Character, Integer> hash = new HashMap<>();

    public String getWord() {
        return word;
    }

    public void setWord(String word) {
        this.word = word;
    }

    public void countCharacterOfWord() {
        for (char ch : word.toCharArray()) {
            if (ch == ' ') continue;
            if (hash.containsKey(ch)) {
                hash.put(ch, hash.get(ch) + 1);
            } else {
                hash.put(ch, 1);
            }
        }
    }

    public void viewCountCharacterOfWord() {
        System.out.println(hash);
    }
}
