package com.jitendrabuzz.corejava.accessmodifiers;


public class HelloWorld {
    public static void main(String[] args) {
        A1 a1 = new A1();
        a1.callB1AndB2();

        Circle circle = new Circle();
        circle.setRadius(12.5);
        System.out.println("Radius is " + circle.getRadius());
        System.out.println("Area is " + circle.area());
        System.out.println("Circumference is " + circle.circumference());

        Employee employee = new Employee();
        employee.setEmployee(101, "Jitendra Sahoo", 12000.00);
        employee.getEmployee();

        Box b = new Box();
        b.setLength(20);
        b.setBreadth(15);
        b.setHeight(6);
        b.calculateVolume();
        b.calculateSurfaceArea();
        System.out.println("Box volume is " + b.volume);
        System.out.println("Box surface is " + b.surfaceArea);

    }
}

class A1 {
    public void callB1AndB2() {
        B1 b1 = new B1();
        B2 b2 = new B2();

        b1.b1Show();
        b2.b2Show();
    }

}