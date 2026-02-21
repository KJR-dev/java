package com.jitendrabuzz.corejava.userinput2;

public class GreatestThreeNumbers<NUM1 extends Number, NUM2 extends Number, NUM3 extends Number> {
    private NUM1 num1;
    private NUM2 num2;
    private NUM3 num3;

    public void setNumber(NUM1 num1, NUM2 num2, NUM3 num3) {
        this.num1 = num1;
        this.num2 = num2;
        this.num3 = num3;
    }

    public void checkGreatestNumber() {
        int x = num1.intValue();
        int y = num2.intValue();
        int z = num3.intValue();
        if (x > y && x > z) {
            System.out.println(x + " is greatest number");
        } else if (y > z) {
            System.out.println(y + " is greatest number");
        } else {
            System.out.println(z + " is greatest number");
        }
    }
}
