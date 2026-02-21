package com.jitendrabuzz.corejava.inheritance;

public class Circle {
    private int radious;

    public int getRadious() {
        return radious;
    }

    public void setRadious(int radious) {
        this.radious = radious;
    }

    public double getArea() {
        return 3.14 * radious * radious;
    }
}

class ThickCircle extends Circle {
    private int thickness;

    public int getThickness() {
        return thickness;
    }

    public void setThickness(int thickness) {
        this.thickness = thickness;
    }

    public double getThicknessArea() {
        return 3.14 * (getRadious() + thickness) * (getRadious() + thickness) - getArea();
    }

    public double getHollowArea() {
        return getArea();
    }
}
