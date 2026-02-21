package com.jitendrabuzz.javaframework.generics;

public class CommonGenerics {
    public void commonGenericsDriver() {
        Pair<Integer, Integer> pair = new Pair<>(10, 20);
        System.out.println("x is " + pair.getX());
        System.out.println("y is " + pair.getY());
    }
}
