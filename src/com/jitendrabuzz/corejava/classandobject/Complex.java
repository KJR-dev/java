// Define a class Complex to represent a complex number.Declare instance member variables to store real and imaginary part of a complex number, also define instance member functions to set values of complex number and print values of complex number

package com.jitendrabuzz.corejava.classandobject;

public class Complex {
    private int real;
    private int imag;

    public void setValue(int real, int imag) {
        this.real = real;
        this.imag = imag;
    }

    public void printValue() {
        System.out.println(real + "+" + imag + "i");
    }
}
