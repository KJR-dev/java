package com.jitendrabuzz.corejava.classandobject;

public class RepresentTime {
    private int hr, min, sec;

    public void setTime(int hr, int min, int sec) {
        this.hr = hr;
        this.min = min;
        this.sec = sec;
    }

    public void showTime() {
        System.out.println(hr + " hr" + min + " min" + sec + " sec");
    }

}
