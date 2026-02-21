package com.jitendrabuzz.corejava.packageandimport;

public class CommonPackage {
    public void PackageDriver() {
        PrintDate.printDate();

        PrintTime.printTime();

        RandomNumber randomNumber = new RandomNumber();
        System.out.println("Random number is :- " + randomNumber.getRandom_number());

        Quadratic quadratic = new Quadratic();
        quadratic.setValue(1, -5, 6);
        quadratic.showValue();
        quadratic.calculateQuadratic();
    }
}
