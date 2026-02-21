package com.jitendrabuzz.corejava.accessmodifiers;

public class Box {
    private int length, breadth, height;
    protected int volume, surfaceArea;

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

    public void calculateVolume() {
        volume = (length * breadth * height);
    }

    public void calculateSurfaceArea() {
        surfaceArea = 2 * (length * breadth + breadth * height + height * length);
    }
}