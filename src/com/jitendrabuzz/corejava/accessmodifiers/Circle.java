package com.jitendrabuzz.corejava.accessmodifiers;

public class Circle {
    private final double PI = 3.14;
    private double radius;

    public void setRadius(double radius) {
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    public double area() {
        return PI * radius * radius;
    }

    public double circumference() {
        return 2 * PI * radius;
    }
}
