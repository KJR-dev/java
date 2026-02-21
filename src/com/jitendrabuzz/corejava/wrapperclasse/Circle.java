package com.jitendrabuzz.corejava.wrapperclasse;

public class Circle {
    private Double radius;
    private final Double PI = 3.14;

    public void setRadius(Double radius) {
        this.radius = radius;
    }

    public Double getRadius() {
        return radius;
    }

    public Double getArea() {
        return PI * radius * radius;
    }

    public Double getCircumferene() {
        return 2 * PI * radius;
    }

}
