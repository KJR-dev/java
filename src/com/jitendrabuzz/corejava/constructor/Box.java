package com.jitendrabuzz.corejava.constructor;

public class Box {
    private int length, breadth, height;

    public Box() {
        length = 5;
        breadth = 6;
        height = 7;
        System.out.println("default constructor " + length + breadth + height);
    }

    public Box(int length) {
        this.length = length;
        System.out.println("one parameterize constructor " + length + breadth + height);
    }

    public Box(int length, int breadth, int height) {
        this.length = length;
        this.breadth = breadth;
        this.height = height;
        System.out.println("Three parameterize constructor " + length + breadth + height);
    }

}
