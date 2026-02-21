package com.jitendrabuzz.javaframework.generics;

public class Pair<K, V> {
    private K x;
    private V y;

    public Pair(K x, V y) {
        this.x = x;
        this.y = y;
    }

    public K getX() {
        return x;
    }

    public V getY() {
        return y;
    }
}
