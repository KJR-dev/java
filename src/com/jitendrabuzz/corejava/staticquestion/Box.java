package com.jitendrabuzz.corejava.staticquestion;

public class Box {
    private double length, breadth, height;
    private static int countBox;

    public Box() {
        ++countBox;
    }

    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        this.length = length;
    }

    public double getBreadth() {
        return breadth;
    }

    public void setBreadth(double breadth) {
        this.breadth = breadth;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public static int getCountBox() {
        return countBox;
    }
    
}
