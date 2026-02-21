package com.jitendrabuzz.corejava.constructor;

public class Time {
    private int hr, min, sec;

    public Time() {
        hr = 5;
        min = 6;
        sec = 7;
        System.out.println("default constructor " + hr + min + sec);
    }

    public Time(int sec) {
        this.sec = sec;
        System.out.println("one parameterize constructor " + hr + min + sec);
    }

    public Time(int hr, int min, int sec) {
        this.hr = hr;
        this.min = min;
        this.sec = sec;
        System.out.println("Three parameterize constructor " + hr + min + sec);
    }
}
