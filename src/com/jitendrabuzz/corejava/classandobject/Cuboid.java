package com.jitendrabuzz.corejava.classandobject;

public class Cuboid {
    private int length, breadth, height;

    public int getLength() {
        return length;
    }

    public void setLength(int length) {
        this.length = length;
    }

    public int getBreadth() {
        return breadth;
    }

    public void setBreadth(int breadth) {
        this.breadth = breadth;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public int getVolume() {
        return length * breadth * height;
    }

    public int getSurfaceArea() {
        return 2 * (length * breadth + breadth * height + height * length);
    }
}
