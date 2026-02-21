package com.jitendrabuzz.corejava.packageandimport;

public class RandomNumber {
    private int random_number;

    public int getRandom_number() {
        double temp = Math.random() * 100 + 100;
        return (int) temp;
    }
}
